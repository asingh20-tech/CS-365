package assignment2;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.FileReader;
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
//    public static WikiPedia readJSON(int x){
//        String filePath = String.format("data/sites/site%03d.json", x);
//
//        StringBuilder jsonString = new StringBuilder();
//        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//            String line;
//
//            while ((line = br.readLine()) != null) {
//                jsonString.append(line);
//            }
//        } catch (IOException e) {

//            System.err.println("An error occurred while reading the file: " + e.getMessage());
//        }
//
//        JsonElement jsonElement = JsonParser.parseString(jsonString.toString());
//        JsonObject jsonObject = jsonElement.getAsJsonObject();
//
//        String url = jsonObject.get("url").getAsString();
//        String title = jsonObject.get("title").getAsString();
//        JsonObject frequencies = jsonObject.getAsJsonObject("wordFrequencies");
//
//
//        return  WikiPedia(url , title , frequencies);
//    }
}
