package assignment3;


import java.util.ArrayList;

public class Node implements java.io.Serializable{
    private static final long serialVersionUID = 1L;

    WikiPedia page;
    ArrayList<Edge> edges;
    Node disjointSet;
    int disjointSetSize;
    Double best;
    Node parent;


    public Node(WikiPedia p){
        page = p;
        edges = new ArrayList<>();

    }

    void initializeDisjointSet() {
        disjointSet = this;
        disjointSetSize = 1;
    }
    Node findDisjointSet() {
        Node d = disjointSet, t = d;
        while (t != (t = t.disjointSet)); // OK in Java, not C

        while (d != t) { // compress
            Node p = d.disjointSet; d.disjointSet = t; d = p;
        }
        return t;
    }
    void unionDisjointSets(Node x, Node y) {
        Node a = x.findDisjointSet(), b = y.findDisjointSet();
        if (a != b) {
            if (a.disjointSetSize < b.disjointSetSize) {
                a.disjointSet = b;
                b.disjointSetSize += a.disjointSetSize;
            } else {
                b.disjointSet = a;
                a.disjointSetSize += b.disjointSetSize;
            }
        }
    }
}
