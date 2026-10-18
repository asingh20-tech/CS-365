package assignment2;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Storage {

    public static void writeJSON(WikiPedia wiki , int x ) {
            String filePath = String.format("data/sites/site%03d.json", x);

            Gson gson = new Gson();
            JsonObject json = new JsonObject();

            json.addProperty("url", wiki.url);
            json.addProperty("title", wiki.title);
            json.add("wordFrequencies", gson.toJsonTree(wiki.ht.getMap()));

            String jsonString = gson.toJson(json);

            try (FileWriter writer = new FileWriter(filePath)) {
                writer.write(jsonString);
                System.out.println("Successfully wrote to the file.");
            } catch (IOException e) {
                System.out.println("An error occurred while writing the file.");
                e.printStackTrace();
            }

    }
}
