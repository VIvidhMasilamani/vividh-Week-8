package com.example.vividhweek8;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    // This method will load our movies from the raw/movies.json file
    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<Movie>();

        try {
            // 1. Open the file from the raw folder
            InputStream inputStream = context.getResources().openRawResource(R.raw.movies);
            
            // 2. Read the file line by line
            InputStreamReader inputReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputReader);
            
            StringBuilder fullText = new StringBuilder();
            String currentLine = "";
            
            // We read every line and add it to our fullText variable
            while ((currentLine = bufferedReader.readLine()) != null) {
                fullText.append(currentLine);
            }
            
            // 3. Convert the text we read into a JSON Array
            JSONArray jsonArray = new JSONArray(fullText.toString());

            // 4. Loop through every item in the JSON Array
            for (int i = 0; i < jsonArray.length(); i++) {
                // Get the individual JSON object at this position
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                // Get the individual pieces of data
                // We use "opt" methods to avoid crashing if a field is missing
                String title = jsonObject.optString("title", "Unknown Title");
                String genre = jsonObject.optString("genre", "Unknown Genre");
                String poster = jsonObject.optString("poster", "");
                
                // For the year, we have to be careful since it's a number
                int year = 0;
                if (jsonObject.has("year")) {
                    // Try to get it as an int, but don't crash if it fails
                    try {
                        year = jsonObject.getInt("year");
                    } catch (Exception e) {
                        // If it's not a number (like "2014" or "ninety-four"), this handles it
                        year = 0;
                    }
                }

                // 5. Create a new Movie object and add it to our list
                Movie newMovie = new Movie(title, year, genre, poster);
                movieList.add(newMovie);
            }

            // Close the readers to save memory
            bufferedReader.close();
            inputReader.close();
            inputStream.close();

        } catch (Exception e) {
            // This prints errors to the Logcat if something goes wrong
            Log.e("JsonUtils", "Error loading JSON: " + e.getMessage());
        }

        return movieList;
    }
}
