package assignment3;


import java.util.ArrayList;

public class Node {
    WikiPedia page;
    ArrayList<Edge> edges;

    public Node(WikiPedia p){
        page = p;
        edges = new ArrayList<>();
    }
}
