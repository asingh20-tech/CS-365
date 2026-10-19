package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Clustering {

    public static ArrayList<Cluster> selectingCluster(ArrayList<WikiPedia> pages , int k ){
        ArrayList<Cluster> clusters = new ArrayList<>();

        if (k <= 0 || k > pages.size()) {
            throw new IllegalArgumentException("Invalid number of clusters");
        }

        ArrayList<WikiPedia> shuffledPages = new ArrayList<>(pages);
        Collections.shuffle(shuffledPages);

        for (int i = 0; i < k; i++) {
            WikiPedia p = shuffledPages.get(i);
            Cluster cluster = new Cluster(i, p);
            clusters.add(cluster);
        }
        return clusters;
    }
}

