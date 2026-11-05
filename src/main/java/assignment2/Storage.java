package assignment2;
import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;

public class Storage {

    public  static  void writeObject(WikiPedia wiki , int x){

        String filePath = String.format("data/sites/site%03d.ser", x);

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

                oos.writeObject(wiki);
                System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static WikiPedia readObject(Path path) {

        WikiPedia wiki = null;

        try (FileInputStream fis = new FileInputStream(path.toFile());
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            wiki = (WikiPedia) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + path.toFile() + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return wiki;
    }

    public static void writeCluster (ArrayList<Cluster> clusters , int k ){
        String filePath = String.format("data/clusters/K%03d.ser", k);

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(clusters);
            System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public  static ArrayList<Cluster> readCluster (int k){
        String filePath = String.format("data/clusters/K%03d.ser", k);
        ArrayList<Cluster> cluster = null;
        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            cluster = (ArrayList<Cluster>) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + filePath+ " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }
        return  cluster;
    }

}
