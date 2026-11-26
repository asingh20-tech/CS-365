package assignment3;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.File;
import java.io.IOException;
import org.jsoup.HttpStatusException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.util.ArrayDeque;




public class Loader {
    public static void main(String[] args) {
        ArrayDeque<String> deq = new ArrayDeque<>();
        HashSet<String> visited = new HashSet<>();
        HashSet<String> downloadedUrls = new HashSet<>();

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


             while( !deq.isEmpty() && (pages.size() < 20) ){
                 String line = deq.pollFirst();
                try {
                    HashSet<String> outgoingLink = new HashSet<>();
                    Document docs = Jsoup.connect(line).get();

                    String finalUrl = docs.location();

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

//                    System.out.println(outgoingLink);
//                    System.out.println(outgoingLink.size());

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

//                    Storage.writeObject(w, i);



                }catch (HttpStatusException e) {
                    System.err.println("HTTP error fetching URL. Status: " + e.getStatusCode() + ", URL: " + e.getUrl());
                } catch (IOException e) {
                    System.err.println("Connection or network error: " + e.getMessage());
                }

            }
            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(documentFrequency);
            }

//            for (int s = 5; s <= 10; s++) {
//                if (s > pages.size()) {
//                    break;
//                }
//                ArrayList<Cluster> clusters = Clustering.clustering(pages, documentFrequency, s);
//                Storage.writeCluster(clusters, s);
//            }

            System.out.println("Total websites: " + pages.size());

            for (WikiPedia page : pages) {
                System.out.println("Website: " + page.title);
                System.out.println("Outgoing links: " + page.outgoingLinks.size());
            }

            System.out.println("Pages: " + pages.size());
            System.out.println("Downloaded URLs: " + downloadedUrls.size());
            System.out.println("Visited URLs: " + visited.size());
            System.out.println("Deque size: " + deq.size());

            System.out.println("Document frequency unique words: " + documentFrequency.size);
            System.out.println("Algorithm document :" + documentFrequency.getCount("algorithm"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
