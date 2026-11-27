package assignment3;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.File;
import java.io.IOException;
import org.jsoup.HttpStatusException;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.util.ArrayDeque;
import java.util.HashMap;




public class Loader {
    public static void main(String[] args) {
        ArrayDeque<String> deq = new ArrayDeque<>();
        HashSet<String> visited = new HashSet<>();
        HashSet<String> downloadedUrls = new HashSet<>();
        HashMap<String,String> redirectUrl = new HashMap<>();


        File urls = new File("roots.txt");

        try(Scanner sc = new Scanner(urls)) {

            ArrayList<WikiPedia> pages = new ArrayList<>();
            HT documentFrequency = new HT();

            for(int i = 0 ; sc.hasNextLine() ; i++){
                String line = sc.nextLine();
                line = line.trim();
                if(!line.isEmpty()){
                    if(!visited.contains(line)){
                        visited.add(line);
                        deq.addLast(line);
                    }
                }
            }


             while( !deq.isEmpty() && (pages.size() < 420) ){
                 String line = deq.pollFirst();
                 if (downloadedUrls.contains(line)) {
                     continue;
                 }
                try {
                    HashSet<String> outgoingLink = new HashSet<>();
                    Thread.sleep(2000);


                    Document docs = Jsoup.connect(line)
                            .userAgent("CSC365-WikipediaGraphCrawler/1.0 (asingh20@oswego.edu)")
                            .get();

                    String finalUrl = docs.location();
//
                    Element canonical = docs.selectFirst("link[rel=canonical]"); // using the cononical to avoid the repeated urls
                    if (canonical != null) {
                        String canonicalUrl = canonical.absUrl("href");

                        if (!canonicalUrl.isEmpty()) {
                            finalUrl = canonicalUrl;
                        }
                    }
                    int fragmentIndex = finalUrl.indexOf('#');
                    if (fragmentIndex != -1) {
                        finalUrl = finalUrl.substring(0, fragmentIndex);
                    }


                    redirectUrl.put(line, finalUrl);
                    if(downloadedUrls.contains(finalUrl)){
                        continue;
                    }

                    Elements links = docs.select("p a[href]");
                    String prefix = "https://en.wikipedia.org/wiki/";


                    for (Element link : links) {

                        String href = link.attr("href");
                        String absoluteUrl = link.absUrl("href");

                        if (!href.startsWith("#")) {
                            int slicedIndex = absoluteUrl.indexOf('#');
                            if (slicedIndex != -1) {
                                absoluteUrl = absoluteUrl.substring(0, slicedIndex);
                            }
                            if (absoluteUrl.startsWith(prefix)) {

                                String articlePath = absoluteUrl.substring(prefix.length());

                                if (!articlePath.contains(":") && !articlePath.contains("?")) {
                                    outgoingLink.add(absoluteUrl);
                                }
                            }
                        }
                    }

                    String word = docs.body().text().replaceAll("\\p{Punct}", "");
                    String regex = "(?i)\\b(i|me|my|myself|we|our|ours|ourselves|you|your|he|him|his|himself|she|her|hers|herself|it|its|they|them|their|theirs|themselves|what|which|who|this|that|these|those|am|is|are|was|were|be|been|being|have|has|had|having|do|does|did|doing|a|an|the|and|but|if|or|because|as|until|while|of|at|by|for|with|about|against|between|into|through|during|before|after|above|below|to|from|up|down|in|out|on|off|over|under|again|further|then|once|here|there|when|where|why|how|all|any|both|each|few|more|most|other|some|such|no|nor|not|only|own|same|so|than|too|very|can|will|just)\\b";
                    String cleaned = word.replaceAll(regex, "");
                    String[] words = cleaned.toLowerCase().split("\\s+");

                    String title = docs.title().replaceAll("\\p{Punct}", "");

                    HT ht = new HT();
                    ht.addAll(words);

                    WikiPedia w = new WikiPedia(finalUrl, title, ht, outgoingLink);
                    pages.add(w);
                    downloadedUrls.add(finalUrl);
                    visited.add(finalUrl);

                    System.out.println("Downloaded: " + pages.size() + " - " + title);


                    for (String url : outgoingLink){
                        if(!visited.contains(url)){
                            visited.add(url);
                            deq.addLast(url);
                        }
                    }


                }catch (HttpStatusException e) {
                    if (e.getStatusCode() == 429) {
                        System.err.println("Rate limited. Stopping crawler.");
                        break;
                    }
                    System.err.println("HTTP error fetching URL. Status: " + e.getStatusCode() + ", URL: " + e.getUrl());
                } catch (IOException e) {
                    System.err.println("Connection or network error: " + e.getMessage());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

             }

            if (pages.size() < 400) {
                System.err.println("Not enough websites collected. Saving cancelled.");
                return;
            }

            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(documentFrequency);
            }
            Storage.writePages(pages);
            Storage.writeDocumentFrequency(documentFrequency);
            Storage.writeRedirectUrl(redirectUrl);
            Graph graph = new Graph(pages, redirectUrl, documentFrequency);
            Storage.writeGraph(graph);


            System.out.println("Total websites: " + pages.size());

            for (WikiPedia page : pages) {
                System.out.println("Website: " + page.title);
                System.out.println("Outgoing links: " + page.outgoingLinks.size());
            }

            System.out.println("Pages: " + pages.size());
            System.out.println("Downloaded URLs: " + downloadedUrls.size());
            System.out.println("Visited URLs: " + visited.size());
            System.out.println("Deque size: " + deq.size());
            System.out.println("redirectURL:" + redirectUrl.size());


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
