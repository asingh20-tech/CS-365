package assignment3;

import java.io.Serializable;
import java.util.HashSet;

public class WikiPedia implements Serializable {
    private static final long serialVersionUID = 1L;

    String url;
    String title;
    HT ht;
    HashSet<String> outgoingLinks;

    public WikiPedia(String u , String t , HT h , HashSet<String> out){
        url = u;
        title = t;
        ht = h;
        outgoingLinks = out;
    }
}
