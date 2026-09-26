package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.nio.file.Path;
import java.nio.file.Files;

import static java.rmi.server.LogStream.log;


public class Main {
    public static class WikiPedia{
        String url;
        String title;
        HT ht;

        public WikiPedia(String u , String t , HT h){
            url = u;
            title = t;
            ht = h;
        }
    }
    public static class Similarity {
        WikiPedia wiki;
        double similarity;

        public Similarity(WikiPedia w, double s) {
            wiki = w;
            similarity = s;
        }
    }


    public static void main(String[] args) {
        File urls = new File("urls.txt");


        try(Scanner sc = new Scanner(urls)) {
            ArrayList<WikiPedia> pages = new ArrayList<>();
            HT doocumentFrequency = new HT();
            for(int i = 0 ; sc.hasNextLine() ; i++){
                String line = sc.nextLine();
                Document docs = Jsoup.connect(line).get();

                String word = docs.body().text().replaceAll("\\p{Punct}", "");
                String regex = "(?i)\\b(i|me|my|myself|we|our|ours|ourselves|you|your|he|him|his|himself|she|her|hers|herself|it|its|they|them|their|theirs|themselves|what|which|who|this|that|these|those|am|is|are|was|were|be|been|being|have|has|had|having|do|does|did|doing|a|an|the|and|but|if|or|because|as|until|while|of|at|by|for|with|about|against|between|into|through|during|before|after|above|below|to|from|up|down|in|out|on|off|over|under|again|further|then|once|here|there|when|where|why|how|all|any|both|each|few|more|most|other|some|such|no|nor|not|only|own|same|so|than|too|very|can|will|just)\\b";
                String cleaned = word.replaceAll(regex, "");
                String [] words = cleaned.toLowerCase().split("\\s+");

                String title = docs.title().replaceAll("\\p{Punct}", "");
                String [] titlewords = title.toLowerCase().split("\\s+");



                HT ht = new HT();
                ht.addAll(words);

                WikiPedia w = new WikiPedia(line, title, ht);
                pages.add(w);

                System.out.println("Page : "+ pages.size()+ "--> "+docs.title()+ "\n-------------\n");

            }


            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(doocumentFrequency);
            }

            ArrayList<Similarity> similarities = new ArrayList<>();

            WikiPedia currentpage = pages.get(0);

            for (int x = 1; x < pages.size(); x++) {
                WikiPedia otherpage = pages.get(x);

                double score = currentpage.ht.compare(otherpage.ht, doocumentFrequency, pages.size() );

                Similarity result = new Similarity(otherpage, score);
                similarities.add(result);

                System.out.println(
                        currentpage.title + "\n" + otherpage.title + "\n" + "SIMILARITY ---> " + score
                );
            }
            similarities.sort((a, b) -> Double.compare(b.similarity, a.similarity));

            System.out.println("\nRECOMMENDATIONS FOR: " + currentpage.title);
            for (int i = 0; i < similarities.size(); i++) {
                Similarity result = similarities.get(i);
                System.out.println( (i + 1) + ". " + result.wiki.title + " --> " + result.similarity);
            }

        } catch (IOException e) {
        e.printStackTrace();
    }
}
}