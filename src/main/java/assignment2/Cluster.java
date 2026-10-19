package assignment2;

import java.util.ArrayList;

public class Cluster {
    int id ;
    WikiPedia medoid;
    ArrayList<WikiPedia> members = new ArrayList<>();

    public Cluster(int i , WikiPedia m ){
        id = i ;
        medoid = m;

    }
}
