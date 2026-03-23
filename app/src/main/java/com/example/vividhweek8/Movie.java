package com.example.vividhweek8;

public class Movie {
    // These are the private variables that store the movie data
    private String title;
    private int year;
    private String genre;
    private String posterResource;

    // This is the constructor used to create a new Movie object
    public Movie(String title, int year, String genre, String posterResource) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.posterResource = posterResource;
    }

    // Getter for the Title
    public String getTitle() {
        return title;
    }

    // Setter for the Title
    public void setTitle(String title) {
        this.title = title;
    }

    // Getter for the Year
    public int getYear() {
        return year;
    }

    // Setter for the Year
    public void setYear(int year) {
        this.year = year;
    }

    // Getter for the Genre
    public String getGenre() {
        return genre;
    }

    // Setter for the Genre
    public void setGenre(String genre) {
        this.genre = genre;
    }

    // Getter for the Poster Resource name
    public String getPosterResource() {
        return posterResource;
    }

    // Setter for the Poster Resource name
    public void setPosterResource(String posterResource) {
        this.posterResource = posterResource;
    }
}
