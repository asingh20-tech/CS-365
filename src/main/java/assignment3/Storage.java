package assignment3;

import java.io.*;
import java.util.ArrayList;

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
}
