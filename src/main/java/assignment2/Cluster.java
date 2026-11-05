package assignment2;

import java.io.Serializable;
import java.util.ArrayList;

public class Cluster implements Serializable {
    private static final long serialVersionUID = 1L;
    int number;
    WikiPedia medoid;
    ArrayList<WikiPedia> members = new ArrayList<>();

    public Cluster(int i, WikiPedia m) {
        number = i;
        medoid = m;

    }
}