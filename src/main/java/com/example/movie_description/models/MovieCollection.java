package com.example.movie_description.models;


import java.util.ArrayList;
import java.util.List;

public class MovieCollection {

    private static final List<Movie> movies = new ArrayList<>();

    public static void add(Movie movie) {
        movies.add(movie);
    }

    public static List<Movie> getAll() {
        return movies;
    }
}