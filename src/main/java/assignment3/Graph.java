package assignment3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Graph implements java.io.Serializable{
    private static final long serialVersionUID = 1L;

    HashMap<String, Node> nodes;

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

    }
}
