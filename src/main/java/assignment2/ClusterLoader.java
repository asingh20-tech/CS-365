package assignment2;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import java.util.regex.Pattern;
import java.util.stream.Stream;

public class ClusterLoader {
    public static void main(String[] args) {
        Path path = Paths.get("data/sites");

        try (Stream<Path> stream = Files.list(path)) {

            ArrayList<WikiPedia> pages = new ArrayList<>();
            HT documentFrequency = new HT();

            Pattern pattern = Pattern.compile("^site\\d+\\.ser$");

            stream.filter(p -> pattern.matcher(p.getFileName().toString()).matches())
                    .forEach(p -> {
                        WikiPedia w = Storage.readObject(p);
                        if (w != null) {
                            pages.add(w);
                        }
                    });

            for (int s = 0 ; s < pages.size(); s++){
                WikiPedia page = pages.get(s);
                page.ht.addAllHash(documentFrequency);
            }
            for (int s = 5; s <= 10; s++) {
                if (s > pages.size()) {
                    break;
                }
                ArrayList<Cluster> clusters = Clustering.clustering(pages, documentFrequency, s);
                Storage.writeCluster(clusters, s);
            }

        } catch (IOException e) {
            System.err.println("Error reading directory: " + e.getMessage());
        }
    }
}
