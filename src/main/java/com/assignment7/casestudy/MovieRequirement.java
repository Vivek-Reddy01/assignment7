package com.assignment7.casestudy;

import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MovieRequirement {
	  public static void highRatedMovies(List<Movie> movies) {
	        movies.stream()
	                .filter(m -> m.rating > 8.0)
	                .forEach(System.out::println);
	    }
	 	public static void actionMovies(List<Movie> movies) {
	        movies.stream()
	                .filter(m -> m.genre.equalsIgnoreCase("Action"))
	                .forEach(System.out::println);
	    }
	 
	    public static void totalMovies(List<Movie> movies) {
	        System.out.println("Total Movies: " + movies.size());
	    }
	 
	    public static void sortByRating(List<Movie> movies) {
	        movies.stream()
	                .sorted((a, b) -> Double.compare(b.rating, a.rating))
	                .forEach(System.out::println);
	    }
	 
	    public static void recentMovies(List<Movie> movies) {
	        movies.stream()
	                .filter(m -> m.releaseYear > 2020)
	                .forEach(System.out::println);
	    }
	 
	    public static void averageRating(List<Movie> movies) {
	        double avg = movies.stream()
	                .mapToDouble(m -> m.rating)
	                .average()
	                .orElse(0);
	        System.out.println("Average Rating: " + avg);
	    }
	    
	    public static void recommendMovies(List<Movie> movies, String genre) {

	        movies.stream()
	              .filter(m -> m.genre.equalsIgnoreCase(genre))
	              .sorted((a,b) -> Double.compare(b.rating, a.rating))
	              .limit(3)
	              .forEach(System.out::println);
	    }
	 
	    public static void groupByGenre(List<Movie> movies) {
	        Map<String, Long> map = movies.stream()
	                .collect(Collectors.groupingBy(m -> m.genre, Collectors.counting()));
	 
	        map.forEach((k, v) -> System.out.println(k + ": " + v));
	    }
	 
	    public static void top5Movies(List<Movie> movies) {
	        movies.stream()
	                .sorted((a, b) -> Long.compare(b.views, a.views))
	                .limit(5)
	                .forEach(System.out::println);
	    }
	 
	    public static void durationMovies(List<Movie> movies) {
	        movies.stream()
	                .filter(m -> m.duration >= 90 && m.duration <= 120)
	                .forEach(System.out::println);
	    }
	 
	    public static void trendingMovies(List<Movie> movies) {
	        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
	 
	        movies.stream()
	                .filter(m -> (currentYear - m.releaseYear <= 2)
	                        && m.rating > 7.5
	                        && m.views > 500000)
	                .forEach(System.out::println);
	    }

}
