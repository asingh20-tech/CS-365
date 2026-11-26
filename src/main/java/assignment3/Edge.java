package assignment3;

public class Edge {
    Node src;
    Node dst;
    double weight;

    public Edge(Node s, Node d, double w){
        src = s;
        dst = d;
        weight = w;
    }
}
