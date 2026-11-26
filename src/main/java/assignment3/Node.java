package assignment3;


import java.util.ArrayList;

public class Node implements java.io.Serializable{
    private static final long serialVersionUID = 1L;

    WikiPedia page;
    ArrayList<Edge> edges;

    public Node(WikiPedia p){
        page = p;
        edges = new ArrayList<>();
    }
}
