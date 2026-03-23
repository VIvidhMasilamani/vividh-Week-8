package com.example.vividhweek8;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtil {
    private static final String TAG = "JsonUtil";

    public static List<Movie> loadMovies(Context context) {
        List<Movie> movies = new ArrayList<>();
        String jsonContent = loadJSONFromRaw(context, R.raw.movies);

        if (jsonContent == null || jsonContent.isEmpty()) {
            Log.e(TAG, "JSON file not found or is empty");
            return movies;
        }

        try {
            JSONArray jsonArray = new JSONArray(jsonContent);
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    
                    String title = obj.optString("title", "Unknown Title");
                    
                    // Robust year parsing
                    Integer year = 0;
                    if (obj.has("year")) {
                        Object yearVal = obj.get("year");
                        if (yearVal instanceof Integer) {
                            year = (Integer) yearVal;
                        } else if (yearVal instanceof String) {
                            try {
                                year = Integer.parseInt((String) yearVal);
                            } catch (NumberFormatException e) {
                                Log.w(TAG, "Invalid year format at index " + i + ": " + yearVal);
                            }
                        } else if (yearVal instanceof Double) {
                            year = ((Double) yearVal).intValue();
                        }
                    }

                    String genre = obj.optString("genre", "Unknown Genre");
                    String poster = obj.optString("poster", "");

                    movies.add(new Movie(title, year, genre, poster));
                    
                } catch (JSONException e) {
                    Log.e(TAG, "Error parsing object at index " + i, e);
                }
            }
        } catch (JSONException e) {
            Log.e(TAG, "Invalid JSON format: root is not an array", e);
        }

        return movies;
    }

    private static String loadJSONFromRaw(Context context, int resourceId) {
        StringBuilder stringBuilder = new StringBuilder();
        try (InputStream is = context.getResources().openRawResource(resourceId);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
            return stringBuilder.toString();
        } catch (Exception e) {
            Log.e(TAG, "File not found or read error", e);
            return null;
        }
    }
}
