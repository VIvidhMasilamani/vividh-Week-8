package com.example.vividhweek8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    // A list to hold the movies we want to show
    private List<Movie> moviesList;

    // The Constructor to initialize the adapter with movie data
    public MovieAdapter(List<Movie> moviesList) {
        this.moviesList = moviesList;
    }

    // This method is called by the RecyclerView to create a new movie item layout
    @Override
    public MovieViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // We take the layout file (movie_item.xml) and turn it into a View
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.movie_item, parent, false);
        return new MovieViewHolder(view);
    }

    // This method is called to put data into the View
    @Override
    public void onBindViewHolder(MovieViewHolder holder, int position) {
        // Find which movie to show based on its position in the list
        Movie currentMovie = moviesList.get(position);
        
        // Put the data from the movie object into the TextViews
        holder.titleTextView.setText(currentMovie.getTitle());
        holder.yearTextView.setText("Year: " + String.valueOf(currentMovie.getYear()));
        holder.genreTextView.setText("Genre: " + currentMovie.getGenre());
        
        // Set a default image (Android icon) as the poster for now
        holder.posterImageView.setImageResource(android.R.drawable.ic_menu_gallery);
    }

    // This method tells the RecyclerView how many movies are in our list
    @Override
    public int getItemCount() {
        if (moviesList == null) {
            return 0;
        } else {
            return moviesList.size();
        }
    }

    // This method allows us to refresh the movie list if it changes
    public void updateMovies(List<Movie> newList) {
        this.moviesList = newList;
        notifyDataSetChanged();
    }

    // This class is the "Holder" that keeps references to the views in our movie_item layout
    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        public ImageView posterImageView;
        public TextView titleTextView;
        public TextView yearTextView;
        public TextView genreTextView;

        public MovieViewHolder(View itemView) {
            super(itemView);
            // We link the variables to the IDs in the XML layout
            posterImageView = itemView.findViewById(R.id.posterImageView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            yearTextView = itemView.findViewById(R.id.yearTextView);
            genreTextView = itemView.findViewById(R.id.genreTextView);
        }
    }
}
