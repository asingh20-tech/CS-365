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
        for (int s = 0; s < clusters.size(); s++) {
            clusters.get(s).members.clear(); // clear the cluster before every iteration
        }
        for (int j = 0; j < pages.size(); j++) {
            double highestScore = Double.NEGATIVE_INFINITY;
            Cluster bestCluster = null;
            for (int i = 0; i < clusters.size(); i++) {
                double score = pages.get(j).ht.compare(clusters.get(i).medoid.ht, documentFrequency, pages.size());
                if (score > highestScore) {
                    highestScore = score;
                    bestCluster = clusters.get(i);
                }
            }
            bestCluster.members.add(pages.get(j));
        }
    }

    public static void updateKmedoid(ArrayList<Cluster> clusters, HT documentFrequency, int size) {
        for (int i = 0; i < clusters.size(); i++) {
            Cluster currentCluster = clusters.get(i);
            WikiPedia bestMedoid = clusters.get(i).medoid;
            double highestSimilarity = Double.NEGATIVE_INFINITY;
            for (int j = 0; j < currentCluster.members.size(); j++) {
                double totalSimilarity = 0.0;
                for (int k = 0; k < currentCluster.members.size(); k++) {
                    if (j == k) {
                        continue;
                    }
                    double score = currentCluster.members.get(j).ht.compare(currentCluster.members.get(k).ht, documentFrequency, size);
                    totalSimilarity += score;
                }
                if (highestSimilarity < totalSimilarity) {
                    highestSimilarity = totalSimilarity;
                    bestMedoid = currentCluster.members.get(j);
                }
            }
            currentCluster.medoid = bestMedoid;
        }
    }

    public static ArrayList<Cluster> clustering(ArrayList<WikiPedia> pages, HT documentFrequency, int k) {
        ArrayList<Cluster> clusters = selectTopKCluster(pages, k);
        for (int i = 0; i < 100; i++) {
            boolean changed = false;
            comparePages(pages, clusters, documentFrequency);
            ArrayList<WikiPedia> oldMedoids = new ArrayList<>();
            for (int j = 0; j < clusters.size(); j++) {
                oldMedoids.add(clusters.get(j).medoid);
            }
            updateKmedoid(clusters, documentFrequency, pages.size());
            for (int m = 0; m < clusters.size(); m++) {
                if (oldMedoids.get(m) != clusters.get(m).medoid) {
                    changed = true;
                }
            }
            if (changed == true){
                continue;
            }
            if (changed == false){
                break;
            }
        }
        comparePages(pages, clusters, documentFrequency);
        return clusters;
    }
}
