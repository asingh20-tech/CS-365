package assignment2;


import java.awt.*;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;
import javax.swing.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.stream.Stream;
import java.util.regex.Pattern;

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
        for (int i = 0; i < Math.min(2,similarities.size()); i++) {
            Similarity result = similarities.get(i);
            output.append("\n"+ (i + 1) + ". " + result.wiki.title + " --> " + (result.similarity * 100) + "%");
        }
        return  output;
    }


// =================================GUI========================================

    public static void showGui( ArrayList<WikiPedia > pages , HT documentFrequency){

        JFrame frame = new JFrame("Similarity based web site Recommendation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 650);
        frame.setBackground(Color.BLACK);
        frame.setForeground(Color.white);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));


        JTextArea textArea = new JTextArea(5, 20);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(700, 480));

        // ================= K DROPDOWN =================

        Integer[] numbers = {5, 6, 7, 8, 9, 10};

        JComboBox<Integer> clusterDropdown = new JComboBox<>(numbers);
        clusterDropdown.setPreferredSize(new Dimension(250, 30));

        // ================= PAGE DROPDOWN =================

        String[] pageTitles = new String[pages.size()];

        for (int i = 0; i < pages.size(); i++) {
            pageTitles[i] = pages.get(i).title;
        }

        JComboBox<String> pagesDropdown = new JComboBox<>(pageTitles);
        pagesDropdown.setPreferredSize(new Dimension(350, 30));


        JButton button = new JButton("Run Clustering");
        button.setPreferredSize(new Dimension(190, 40));
        button.setBackground(Color.lightGray);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
        button.setForeground(Color.WHITE);
        button.setOpaque(true);

        button.addActionListener(e -> {
            int selectedIndex = (Integer)clusterDropdown.getSelectedItem();

            long start = System.currentTimeMillis();

            ArrayList<Cluster> output = Storage.readCluster(selectedIndex);

            long end = System.currentTimeMillis();
            System.out.println("loading take: " + (end - start) + " ms");

            WikiPedia currentPage = pages.get(selectedIndex);
            Cluster selectedCluster = null;

            for (int i = 0; i < output.size(); i++) {

                Cluster cluster = output.get(i);

                for (int j = 0; j < cluster.members.size(); j++) {

                    WikiPedia member = cluster.members.get(j);

                    if (member.url.equals(currentPage.url)) {
                        selectedCluster = cluster;
                        break;
                    }
                }
                if (selectedCluster != null) {
                    break;
                }
            }

            StringBuilder result = new StringBuilder();

            result.append("================================\n");
            result.append("ALL CLUSTERS\n");
            result.append("================================\n\n");

            for (int i = 0 ; i < output.size() ; i++){
                Cluster currentCluster = output.get(i);
                result.append("CLUSTER " + (currentCluster.number + 1) + "\n");
                result.append("Medoid: " + currentCluster.medoid.title + "\n");
//                result.append("Total Members: " + currentCluster.members.size() + "\n\n");
//                for (int j = 0; j < currentCluster.members.size(); j++){
//                    WikiPedia member = currentCluster.members.get(j);
//                    result.append((j + 1) + ". " + member.title + "\n");
//                }
                result.append("\n--------------------------------\n\n");
            }
            result.append("Selected Page: ").append(currentPage.title).append("\n");

            result.append("Belongs to Cluster : ").append(selectedCluster.number + 1).append("\n");

            result.append("--> Medoid: ").append(selectedCluster.medoid.title).append("\n");

            result.append("--> Total Members: ").append(selectedCluster.members.size()).append("\n");

            result.append("\n------------------------------\n");
            result.append("TOP 2 SIMILAR WIKIPEDIA PAGES\n");
            result.append("------------------------------\n");

            result.append(pageComparison(pages, currentPage, documentFrequency));



            textArea.setText(result.toString());
            textArea.setCaretPosition(0);
        });

        frame.add(new JLabel("Select K:"));
        frame.add(clusterDropdown);
        frame.add(new JLabel("Select Wikipedia Page:"));
        frame.add(pagesDropdown);
        frame.add(button);
        frame.add(scrollPane);
        frame.setVisible(true);

    }

// =================================GUI========================================



    public static void main(String[] args) {
        Path path = Paths.get("data/sites");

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