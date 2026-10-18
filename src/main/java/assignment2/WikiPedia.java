package assignment2;

import java.io.Serializable;

public class WikiPedia implements Serializable {
    private static final long serialVersionUID = 1L;

        String url;
        String title;
        HT ht;

        public WikiPedia(String u , String t , HT h){
            url = u;
            title = t;
            ht = h;
        }
    }
