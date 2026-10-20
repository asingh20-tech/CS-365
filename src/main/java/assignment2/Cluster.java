package assignment2;

import java.util.ArrayList;

public class Cluster {
    int number;
    WikiPedia medoid;
    ArrayList<WikiPedia> members = new ArrayList<>();

    public Cluster(int i, WikiPedia m) {
        number = i;
        medoid = m;

    }
}