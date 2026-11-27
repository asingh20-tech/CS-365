package assignment3;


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

    }
    public static void FindLinkTakenOrNot (ArrayList<Node> path){
        for (int j = 0; j < path.size() - 1; j++) {
            Node current = path.get(j);
            Node currentNext = path.get(j + 1);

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
