package assignment3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Collections;

public class Graph implements java.io.Serializable{
    private static final long serialVersionUID = 1L;

    HashMap<String, Node> nodes; //url as key and Node

    public Graph(ArrayList<WikiPedia> pages, HashMap<String, String> redirectUrl , HT documentFrequency){
        nodes = new HashMap<>();

        for (int i = 0 ; i < pages.size() ; i ++){
            Node node  = new Node(pages.get(i));
            nodes.put(pages.get(i).url, node);
        }

        for (Node src : nodes.values()){
            HashSet<Node> connected = new HashSet<>();

           for (String link : src.page.outgoingLinks){
               String url = redirectUrl.getOrDefault(link,link);
               Node dst = nodes.get(url);
               if (dst != null){
                   if (src == dst ){
                       continue;
                   }
                   if (connected.contains(dst)){
                       continue;
                   }
                   double weight = (1-src.page.ht.compare(dst.page.ht , documentFrequency , pages.size()));
                   Edge edge = new Edge(src , dst , weight);
                   src.edges.add(edge);
                   connected.add(dst);
                }
           }
        }
    }



    public int countDisjointSets() {
        for (Node src : nodes.values()) {
            src.initializeDisjointSet();
        }
        for (Node src : nodes.values()) {
            for (Edge edge : src.edges) {
                src.unionDisjointSets(edge.src, edge.dst);
            }
        }
        int count = 0 ;
        for (Node src : nodes.values()){
            if (src.disjointSet == src){
                count ++;
            }
        }
        return count;
    }

    public void buildShortestPathTree(Node root, Node destination) {
        PriorityQueue<QueueEntry> pq = new PriorityQueue<>(Comparator.comparingDouble(i-> i.distance));
        for (Node node : nodes.values()){
            node.best = Double.MAX_VALUE;
            node.parent = null;
        }
        root.best = 0.0;
        QueueEntry r = new QueueEntry(root , 0.0);
        pq.add(r);
        QueueEntry p;
        while ( (p = pq.poll()) != null) {
            if (p.distance > p.node.best){ // already got the best path
                continue;
            }
            if (p.node == destination){
                break;
            }
            for (Edge e : p.node.edges) {
                Node s = e.src, d = e.dst;
                double w = s.best + e.weight; // was: w = e.weight;
                if (w < d.best) { // Is this route cheaper than the old route to d?
                    d.parent = s;
                    d.best = w;
                    QueueEntry dqe = new QueueEntry(d,d.best);
                    pq.add(dqe);

                }
            }
        }
    }
    public ArrayList<Node> getShortestPath(Node root , Node destination){
        ArrayList <Node> path = new ArrayList<>();
        buildShortestPathTree(root, destination);
        if (destination.best == Double.MAX_VALUE){
            return path;
        }
        Node current = destination;
        while (current != null) {
            path.add(current);
            current = current.parent;
        }
        Collections.reverse(path);

    return  path;
    }

    private static class QueueEntry {
        final Node node;
        final double distance;

        public QueueEntry(Node node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}
