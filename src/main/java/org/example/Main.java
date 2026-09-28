package org.example;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Array;
import java.util.*;
import javax.swing.*;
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

    public static StringBuilder pageComparison(ArrayList<WikiPedia> pages , WikiPedia currentpage , HT documentFrequency){
        StringBuilder output = new StringBuilder();
        ArrayList<Similarity> similarities = new ArrayList<>();

        for (int j = 1; j < pages.size(); j++) {
            if (pages.get(j) == currentpage){
                continue;
            }

            WikiPedia otherpage = pages.get(j);
            double score = currentpage.ht.compare(otherpage.ht, documentFrequency, pages.size() );
            Similarity result = new Similarity(otherpage, score);
            similarities.add(result);
                  output.append(currentpage.title + "\n" + otherpage.title + "\n" + "SIMILARITY ---> " + score);
        }
        similarities.sort((a, b) -> Double.compare(b.similarity, a.similarity));
        output.append("\nRECOMMENDATIONS FOR: " + currentpage.title);
        for (int i = 0; i < similarities.size(); i++) {
            Similarity result = similarities.get(i);
            output.append("\n"+ (i + 1) + ". " + result.wiki.title + " --> " + result.similarity);
        }
        return  output;
    }


// =================================GUI========================================

    public static void showGui( ArrayList<WikiPedia > pages , HT documentFrequency){

        JFrame frame = new JFrame("Similarity based web site Recommendation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));

        JTextArea textArea = new JTextArea(5, 20);
        textArea.setEditable(false);

        String[] x = new String[pages.size()];
        for(int i = 0 ; i < pages.size(); i++){
            x[i] = pages.get(i).title;
        }

        JComboBox<String> pagesdropdown = new JComboBox<>(x);
        pagesdropdown.setPreferredSize(new Dimension(250, 30));


        JButton button = new JButton("Find Recommendations");
        button.setPreferredSize(new Dimension(190, 40));
        button.addActionListener(e ->  {int selectedIndex = pagesdropdown.getSelectedIndex();
            WikiPedia currentpage = pages.get(selectedIndex);
            ArrayList<Similarity> similarities = new ArrayList<>();
            textArea.setText(pageComparison(pages, currentpage, documentFrequency).toString());}

        frame.add(pagesdropdown);
        frame.add(button);
        frame.setVisible(true);

    }

// =================================GUI========================================



    public static void main(String[] args) {
        StringBuilder Comparepages = new StringBuilder();

        File urls = new File("urls.txt");

        try(Scanner sc = new Scanner(urls)) {

            ArrayList<WikiPedia> pages = new ArrayList<>();
            HT documentFrequency = new HT();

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

            }


            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(documentFrequency);
            }

//            ArrayList<Similarity> similarities = new ArrayList<>();
//
//            WikiPedia currentpage = pages.get(0);
//
//            for (int x = 1; x < pages.size(); x++) {
//
//                WikiPedia otherpage = pages.get(x);
//                double score = currentpage.ht.compare(otherpage.ht, documentFrequency, pages.size() );
//                Similarity result = new Similarity(otherpage, score);
//                similarities.add(result);
//                Comparepages.append(currentpage.title + "\n" + otherpage.title + "\n" + "SIMILARITY ---> " + score);
//                System.out.println(
//                        currentpage.title + "\n" + otherpage.title + "\n" + "SIMILARITY ---> " + score
//               );
//            }
//            similarities.sort((a, b) -> Double.compare(b.similarity, a.similarity));
//
//            System.out.println("\nRECOMMENDATIONS FOR: " + currentpage.title);
//            for (int i = 0; i < similarities.size(); i++) {
//                Similarity result = similarities.get(i);
//                Comparepages.append( "\n" + (i + 1) + ". " + result.wiki.title + " --> " + result.similarity);
//                //System.out.println( (i + 1) + ". " + result.wiki.title + " --> " + result.similarity);
//            }

            showGui(pages, documentFrequency);
        } catch (IOException e) {
        e.printStackTrace();
    }


}

}