package assignment2;
import java.io.*;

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

    public static WikiPedia readObject(int x) {
        String filePath = String.format("data/sites/site%03d.ser", x);
        WikiPedia wiki = null;

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            wiki = (WikiPedia) ois.readObject();

            System.out.println("Object has been successfully deserialized.");

        } catch (java.io.FileNotFoundException e) {
            System.err.println("Error: The file " + filePath + " does not exist yet.");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization:");
            e.printStackTrace();
        }

        return wiki;
    }


}
