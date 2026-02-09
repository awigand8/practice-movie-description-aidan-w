package com.example.movie_description.controllers;

import com.example.movie_description.models.MovieCollection;
import com.example.movie_description.models.Movie;
import com.example.movie_description.service.GeminiService;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/movies")
public class MovieController {

    private final GeminiService geminiService;

    public MovieController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @PostMapping
    public Movie addMovie(
            @RequestParam String title,
            @RequestParam String rating) throws HttpException, IOException {

        String description =
                geminiService.generateDescription(title, rating);

        Movie movie = new Movie(title, rating, description);
        MovieCollection.add(movie);

        return movie;
    }

    @GetMapping
    public List<Movie> getMovies() {
        return MovieCollection.getAll();
    }
}


