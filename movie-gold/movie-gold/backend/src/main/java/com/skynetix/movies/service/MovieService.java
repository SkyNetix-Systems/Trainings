package com.skynetix.movies.service;

import com.skynetix.movies.model.Movie;
import com.skynetix.movies.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository repository) {
        this.movieRepository = repository;
    }

    public List<Movie> getAllMovies(){
        return movieRepository.findAll();
    }
}
