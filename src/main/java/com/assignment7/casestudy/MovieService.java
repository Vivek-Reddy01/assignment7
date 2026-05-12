package com.assignment7.casestudy;

import java.util.*;

public class MovieService {

    public static List<Movie> getAllMovies() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("M1", "KGF", "Action", 2022, 120, 8.5, 900000));
        movies.add(new Movie("M2", "RRR", "Action", 2022, 150, 8.8, 1000000));
        movies.add(new Movie("M3", "Inception", "SciFi", 2010, 140, 9.0, 2000000));
        movies.add(new Movie("M4", "Avatar", "SciFi", 2023, 180, 7.9, 800000));
        movies.add(new Movie("M5", "Joker", "Drama", 2019, 120, 8.4, 1500000));
        movies.add(new Movie("M6", "Pushpa", "Action", 2021, 145, 7.8, 850000));
        movies.add(new Movie("M7", "Titanic", "Romance", 1997, 195, 9.1, 2500000));
        movies.add(new Movie("M8", "Bahubali", "Action", 2015, 160, 8.2, 1800000));
        movies.add(new Movie("M9", "The Dark Knight", "Action", 2008, 152, 9.0, 3000000));
        movies.add(new Movie("M10", "Avengers Endgame", "Action", 2019, 180, 8.4, 3500000));
        movies.add(new Movie("M11", "Interstellar", "SciFi", 2014, 169, 8.9, 2200000));
        movies.add(new Movie("M12", "3 Idiots", "Drama", 2009, 170, 8.4, 1700000));
        movies.add(new Movie("M13", "Dangal", "Drama", 2016, 160, 8.5, 2100000));
        movies.add(new Movie("M14", "Jawan", "Action", 2023, 140, 7.7, 1200000));
        movies.add(new Movie("M15", "Oppenheimer", "Drama", 2023, 180, 8.6, 1900000));
        return movies;
    }
}