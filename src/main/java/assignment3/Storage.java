package assignment3;

import java.io.*;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

public class Storage {
    public  static  void writePages(ArrayList<WikiPedia> pages){

        String filePath = "data/assignment3/pages.ser";

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(pages);
            System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    public static ArrayList<WikiPedia> readPages() {

        ArrayList<WikiPedia> pages = new ArrayList<>();
        String filePath = "data/assignment3/pages.ser";

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            pages = (ArrayList<WikiPedia>) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + filePath + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return pages;
    }

    public  static  void writeDocumentFrequency(HT documentFrequency){

        String filePath = "data/assignment3/documentFrequency.ser";

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(documentFrequency);
            System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static HT readDocumentFrequency() {

        HT documentFrequency = new HT();
        String filePath = "data/assignment3/documentFrequency.ser";

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            documentFrequency = (HT) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + filePath + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return documentFrequency;
    }

    public static void writeRedirectUrl(HashMap<String, String> redirectUrl){
        String filePath = "data/assignment3/redirectUrl.ser";

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(redirectUrl);
            System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static HashMap<String, String> readRedirectUrl(){
        HashMap<String,String> redirectUrl = new HashMap<>();
        String filePath = "data/assignment3/redirectUrl.ser";

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            redirectUrl = (HashMap<String, String>) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + filePath + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return redirectUrl;
    }

    public static void writeGraph(Graph graph){
        String filePath = "data/assignment3/graph.ser";

        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(graph);
            System.out.println("Object has been successfully serialized.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Graph readGraph() {
        Graph graph = null;
        String filePath = "data/assignment3/graph.ser";

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            graph = (Graph) ois.readObject();

            System.out.println("Graph has been successfully deserialized.");

        } catch (FileNotFoundException e) {
            System.err.println("Error: The file " + filePath
                    + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return graph;
    }


}
