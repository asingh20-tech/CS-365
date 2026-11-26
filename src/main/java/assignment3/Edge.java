package assignment3;

public class Edge implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    Node src;
    Node dst;
    double weight;

    public Edge(Node s, Node d, double w){
        src = s;
        dst = d;
        weight = w;
    }
}
