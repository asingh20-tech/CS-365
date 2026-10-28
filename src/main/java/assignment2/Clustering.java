package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Clustering {

    public static ArrayList<Cluster> selectTopKCluster(ArrayList<WikiPedia> pages, int k) {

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

    public static void comparePages(ArrayList<WikiPedia> pages, ArrayList<Cluster> clusters, HT documentFrequency) {
        for (int s = 0 ; s < clusters.size() ; s ++){
            clusters.get(s).members.clear(); // clear the cluster before every iteration
        }
        for (int j = 0; j < pages.size(); j++) {
            double highestScore = Double.NEGATIVE_INFINITY;
            Cluster bestCluster = null;
            for (int i = 0; i < clusters.size(); i++) {
                double score = pages.get(j).ht.compare(clusters.get(i).medoid.ht, documentFrequency, pages.size());
                if (score > highestScore){
                    highestScore = score;
                    bestCluster = clusters.get(i);
                }
            }
            bestCluster.members.add(pages.get(j));
        }
    }
}

