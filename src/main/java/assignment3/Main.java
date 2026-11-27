package assignment3;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        ArrayList <WikiPedia> pages = Storage.readPages();
        HT documentFrequency = Storage.readDocumentFrequency();
        HashMap<String,String> redirectedURL = Storage.readRedirectUrl();

        System.out.println("Total number of websites--> " + pages.size());
        System.out.println("Total unique words in document frequency--> " + documentFrequency.size);
        System.out.println("Total redirect map entries --> " + redirectedURL.size());
//        for (int i = 0 ; i < 2 ; i++){
//            System.out.println("Titles-->  " + pages.get(1).title);
//            System.out.println("Outgoing links-->  " + pages.get(1).outgoingLinks.size());
//        }
        Graph graph = Storage.readGraph();

        if (graph == null) {
            System.out.println("Unable to load graph.");
            return;
        }

        System.out.println("Total websites --> " + pages.size());
        System.out.println("Total graph nodes --> " + graph.nodes.size());
        System.out.println("Number of disjoint sets --> " + graph.countDisjointSets());
        int totalEdges = 0;
        HashSet<String> titles = new HashSet<>();

        for (WikiPedia page : pages) {
            if (!titles.add(page.title)) {
                System.out.println(page.title + " | " + page.url);
            }
        }

        for (Node node : graph.nodes.values()) {
            totalEdges += node.edges.size();
        }
        System.out.println("Total graph edges --> " + totalEdges);

        if (!pages.isEmpty()) {
            Node src = graph.nodes.get(pages.get(0).url);

            System.out.println("Source website --> " + src.page.title);
            System.out.println("Original outgoing links --> " + src.page.outgoingLinks.size());
            System.out.println("Actual graph edges --> " + src.edges.size());

            System.out.println("\nDestination websites:");
            for (Edge edge : src.edges) {
                System.out.println(edge.dst.page.title + " | Weight: " + edge.weight);
            }
        }
        Node src = graph.nodes.get("https://en.wikipedia.org/wiki/Cloud_computing");
        Node dst = graph.nodes.get("https://en.wikipedia.org/wiki/Astronomy");
        ArrayList <Node> path = graph.getShortestPath(src , dst);
        for (int x = 0 ; x < path.size() ; x ++){
            System.out.print(path.get(x).page.title + "  Best  "+ path.get(x).best + "-->");
        }

        showGui(pages , graph);

    }
    public static void showGui(ArrayList<WikiPedia> pages , Graph graph){

        // ================= COLORS =================

        Color backgroundColor = new Color(240, 244, 248);
        Color headerColor = new Color(23, 40, 62);
        Color buttonColor = new Color(37, 99, 235);

        // ================= FRAME =================

        JFrame frame = new JFrame("Wikipedia Shortest Path Finder");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(950, 800);
        frame.setMinimumSize(new Dimension(750, 650));
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(backgroundColor);

        // ================= HEADER =================
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(headerColor);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Wikipedia Shortest Path Finder");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("CSC 365 - Assignment 3");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitleLabel.setForeground(Color.LIGHT_GRAY);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitleLabel);

        // ================= GRAPH STATISTICS =================

        int totalEdges = 0;

        for (Node node : graph.nodes.values()) {
            totalEdges += node.edges.size();
        }

        int disjointSets = graph.countDisjointSets();

        JPanel statisticsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        statisticsPanel.setBackground(backgroundColor);

        JLabel websitesLabel = new JLabel("Websites: " + graph.nodes.size(), SwingConstants.CENTER );
        JLabel edgesLabel = new JLabel("Edges: " + totalEdges, SwingConstants.CENTER);
        JLabel disjointLabel = new JLabel("Disjoint Sets: " + disjointSets, SwingConstants.CENTER);

        JLabel[] statisticsLabels = {websitesLabel, edgesLabel, disjointLabel};

        for (JLabel label : statisticsLabels) {
            label.setFont(new Font("SansSerif", Font.BOLD, 16));
            label.setOpaque(true);
            label.setBackground(Color.WHITE);
            label.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
            statisticsPanel.add(label);
        }

        // ================= PAGE DROPDOWN =================

        String[] pageTitles = new String[pages.size()];

        for (int i = 0; i < pages.size(); i++) {
            pageTitles[i] = pages.get(i).title;
        }

        JComboBox<String> sourceDropdown = new JComboBox<>(pageTitles);
        JComboBox<String> destinationDropdown = new JComboBox<>(pageTitles);

        sourceDropdown.setFont(new Font("SansSerif", Font.PLAIN, 14));
        destinationDropdown.setFont(new Font("SansSerif", Font.PLAIN, 14));

        sourceDropdown.setPreferredSize(new Dimension(400, 35));
        destinationDropdown.setPreferredSize(new Dimension(400, 35));

        JLabel sourceLabel = new JLabel("Select Source Website:");
        JLabel destinationLabel = new JLabel("Select Destination Website:");

        sourceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        destinationLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        // ================= SELECTION PANEL =================

        JPanel selectionPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        selectionPanel.setBackground(backgroundColor);

        selectionPanel.add(sourceLabel);
        selectionPanel.add(sourceDropdown);

        selectionPanel.add(destinationLabel);
        selectionPanel.add(destinationDropdown);

        // ================= BUTTON =================

        JButton findShortestPathButton = new JButton("Find Shortest Path");
        findShortestPathButton.setPreferredSize(new Dimension(220, 40));
        findShortestPathButton.setBackground(buttonColor);
        findShortestPathButton.setForeground(Color.WHITE);
        findShortestPathButton.setFocusPainted(false);
        findShortestPathButton.setOpaque(true);
        findShortestPathButton.setBorderPainted(false);
        findShortestPathButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(backgroundColor);
        buttonPanel.add(findShortestPathButton);

        // ================= TEXT AREA =================

        JTextArea textArea = new JTextArea();

        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setBackground(Color.WHITE);
        textArea.setForeground(headerColor);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        textArea.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        textArea.setText("Select a source and destination website.\n\n" + "Click Find Shortest Path to display the results.");

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("SHORTEST PATH RESULTS"));

        // ================= ACTION LISTENER =================

        findShortestPathButton.addActionListener(e -> {
            int srcIndex = sourceDropdown.getSelectedIndex();
            int dstIndex = destinationDropdown.getSelectedIndex();

            if (srcIndex == -1 || dstIndex == -1) {
                textArea.setText("Please select both websites.");
                return;
            }

            String srcUrl = pages.get(srcIndex).url;
            String dstUrl = pages.get(dstIndex).url;

            Node source = graph.nodes.get(srcUrl);
            Node destination = graph.nodes.get(dstUrl);

            if (source == null || destination == null) {
                textArea.setText("Unable to find the selected graph nodes.");
                return;
            }

            ArrayList <Node> path = graph.getShortestPath(source , destination);

            for (int x = 0 ; x < path.size() ; x ++){
                System.out.print("Page Title " + path.get(x).page.title + "  Best : "+ path.get(x).best + "\n" + "| \n" + "V \n");
            }

            // ================= DISPLAY RESULTS =================
            StringBuilder result = new StringBuilder();

            result.append("========================================\n");
            result.append("         SHORTEST PATH RESULTS\n");
            result.append("========================================\n\n");

            result.append("Source: ").append(source.page.title).append("\n");
            result.append("Destination: ").append(destination.page.title).append("\n\n");

            result.append("----------------------------------------\n");
            result.append("SHORTEST PATH\n");
            result.append("----------------------------------------\n\n");

            for (int x = 0; x < path.size(); x++) {
                Node current = path.get(x);
                result.append(x + 1).append(". ").append(current.page.title).append("\n");
                result.append("   Cumulative distance: ").append(String.format("%.6f", current.best)).append("\n");
            }
            result.append("Total weighted distance: ").append(String.format("%.6f", destination.best)).append("\n");
            result.append("Number of websites in path: ").append(path.size()).append("\n");

            result.append("\n========================================\n");
            result.append("       LINKS TAKEN AND NOT TAKEN\n");
            result.append("========================================\n\n");

            result.append(FindLinkTakenOrNot(path));
            textArea.setText(result.toString());

        });
        // ================= CONTROL PANEL =================

        JPanel controlPanel = new JPanel();

        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));

        controlPanel.setBackground(backgroundColor);

        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 0, 20));

        controlPanel.add(statisticsPanel);
        controlPanel.add(Box.createVerticalStrut(15));
        controlPanel.add(selectionPanel);
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(buttonPanel);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBackground(backgroundColor);

        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        mainPanel.add(controlPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);


        // ================= ADD COMPONENTS =================

        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);

        frame.setVisible(true);

    }

    public static StringBuilder FindLinkTakenOrNot (ArrayList<Node> path){
        StringBuilder result = new StringBuilder();

        for (int j = 0; j < path.size() - 1; j++) {
            Node current = path.get(j);
            Node currentNext = path.get(j + 1);

            result.append("STEP ").append(j + 1).append("\n");
            result.append("Current website: ").append(current.page.title).append("\n");
            result.append("Next website: ").append(currentNext.page.title).append("\n");
            result.append("Total available links: ").append(current.edges.size()).append("\n\n");

            result.append("LINK TAKEN:\n");
            for (int t = 0; t < current.edges.size(); t++) {
                Edge edge = current.edges.get(t);
                if (edge.dst == currentNext) {
                    result.append("|| LINK TAKEN ||").append(edge.dst.page.title).append(" | Weight: ").append(edge.weight).append("\n");
                }
            }





            System.out.println("\nCurrent page title: " + current.page.title);

            for (int t = 0; t < current.edges.size(); t++) {
                Edge edge = current.edges.get(t);

                if (edge.dst == currentNext) {
                    System.out.println("Link taken: " + edge.dst.page.title + " | Weight: " + edge.weight);
                } else {
                    System.out.println("Link not taken: " + edge.dst.page.title + " | Weight: " + edge.weight);
                }
            }
        }
    }
}
