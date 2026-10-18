package assignment2;


import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Array;
import java.util.*;
import javax.swing.*;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.stream.Stream;
import java.util.regex.Pattern;

import static java.rmi.server.LogStream.log;

public class Main {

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

        for (int j = 0; j < pages.size(); j++) {

            if (pages.get(j) == currentpage){
                continue;
            }

            WikiPedia otherpage = pages.get(j);
            double score = currentpage.ht.compare(otherpage.ht, documentFrequency, pages.size() );
            Similarity result = new Similarity(otherpage, score);
            similarities.add(result);
        }
        similarities.sort((a, b) -> Double.compare(b.similarity, a.similarity));

        output.append("\nRECOMMENDATIONS FOR: " + currentpage.title);
        for (int i = 0; i < similarities.size(); i++) {
            Similarity result = similarities.get(i);
            output.append("\n"+ (i + 1) + ". " + result.wiki.title + " --> " + (result.similarity * 100) + "%");
        }
        return  output;
    }


// =================================GUI========================================

    public static void showGui( ArrayList<WikiPedia > pages , HT documentFrequency){

        JFrame frame = new JFrame("Similarity based web site Recommendation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setBackground(Color.BLACK);
        frame.setForeground(Color.white);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));


        JTextArea textArea = new JTextArea(5, 20);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(380, 200));

        String[] x = new String[pages.size()];
        for(int i = 0 ; i < pages.size(); i++){
            x[i] = pages.get(i).title;
        }

        JComboBox<String> pagesdropdown = new JComboBox<>(x);
        pagesdropdown.setPreferredSize(new Dimension(250, 30));


        JButton button = new JButton("Find Recommendations");
        button.setPreferredSize(new Dimension(190, 40));
        button.setBackground(Color.lightGray);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
        button.setForeground(Color.WHITE);
        button.setOpaque(true);

        button.addActionListener(e -> {
            int selectedIndex = pagesdropdown.getSelectedIndex();

            WikiPedia currentpage = pages.get(selectedIndex);

            textArea.setText(pageComparison(pages, currentpage, documentFrequency).toString());
        });

        frame.add(pagesdropdown);
        frame.add(button);
        frame.add(scrollPane);
        frame.setVisible(true);

    }

// =================================GUI========================================



    public static void main(String[] args) {
        StringBuilder Comparepages = new StringBuilder();
        Path path = Paths.get("data/sites");
        File urls = new File("urls.txt");

        try (Stream<Path> stream = Files.list(path)) {


            ArrayList<WikiPedia> pages = new ArrayList<>();
            HT documentFrequency = new HT();

            Pattern pattern = Pattern.compile("^site\\d+\\.ser$");

            stream.filter(p -> pattern.matcher(p.getFileName().toString()).matches())
                    .forEach(p -> {
                        WikiPedia w = Storage.readObject(p);
                        if (w != null) {
                            pages.add(w);
                        }
                    });
            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(documentFrequency);
            }
            showGui(pages, documentFrequency);

        } catch (IOException e) {
            System.err.println("Error reading directory: " + e.getMessage());
        }
    }
}