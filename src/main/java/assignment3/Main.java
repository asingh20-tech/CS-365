package assignment3;


import java.util.ArrayList;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        ArrayList <WikiPedia> pages = Storage.readPages();
        HT documentFrequency = Storage.readDocumentFrequency();
        HashMap<String,String> redirectedURL = Storage.readRedirectUrl();
        System.out.println("Total number of websites--> " + pages.size());
        System.out.println("Total unique words in document frequency--> " + documentFrequency.size);
        System.out.println("Total redirect map entries --> " + redirectedURL.size());
        for (int i = 0 ; i < 2 ; i++){
            System.out.println("Titles-->  " + pages.get(1).title);
            System.out.println("Outgoing links-->  " + pages.get(1).outgoingLinks.size());
        }

    }
}
