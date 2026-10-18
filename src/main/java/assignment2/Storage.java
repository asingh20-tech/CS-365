package assignment2;
import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;

public class Storage {

    public static void writeJSON(WikiPedia wiki) {
        String filePath = ("data/sites/site001.json");
        Gson gson = new Gson();

        String jsonString = gson.toJson(wiki.ht.getMap());
        System.out.println(jsonString);

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(jsonString);
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
            e.printStackTrace();
        }

    }
}
