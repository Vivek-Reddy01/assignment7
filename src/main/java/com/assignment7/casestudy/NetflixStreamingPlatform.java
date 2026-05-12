package com.assignment7.casestudy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NetflixStreamingPlatform {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        List<Movie> movies = MovieService.getAllMovies();
	 
	        while (true) {
	            System.out.println("\n=== NETFLIX MENU ===");
	            System.out.println("1. High Rated Movies");
	            System.out.println("2. Action Movies");
	            System.out.println("3. Total Movies");
	            System.out.println("4. Sort by Rating");
	            System.out.println("5. Movies After 2020");
	            System.out.println("6. Average Rating");
	            System.out.println("7. Group by Genre");
	            System.out.println("8. Top 5 Movies");
	            System.out.println("9. Duration 90-120");
	            System.out.println("10. Trending Movies");
	            System.out.println("11. Recommend by Genre");
	            System.out.println("0. Exit");
	 
	            int choice = sc.nextInt();
	 
	            switch (choice) {
	                case 1:
	                	MovieRequirement.highRatedMovies(movies);
	                	break;
	                case 2:
	                	MovieRequirement.actionMovies(movies);
	                    break;
	                case 3:
	                	MovieRequirement.totalMovies(movies);
	                    break;
	                case 4:
	                	MovieRequirement.sortByRating(movies);
	                    break;
	                case 5:
	                	MovieRequirement.recentMovies(movies);
	                    break;
	                case 6:
	                	MovieRequirement.averageRating(movies);
	                    break;
	                case 7:
	                	MovieRequirement.groupByGenre(movies);
	                    break;
	                case 8:
	                	MovieRequirement.top5Movies(movies);
	                    break;
	                case 9: 
	                	MovieRequirement.durationMovies(movies);
	                	break;
	                case 10:
	                	MovieRequirement.trendingMovies(movies);
	                    break;
	                case 11:
	                	System.out.print("Enter genre: ");
                        String genre = sc.next();
                        MovieRequirement.recommendMovies(movies, genre);
                        break;
	                case 0: {
	                    System.out.println("Exiting...");
	                    return;
	                }
	                default:
	                	System.out.println("Invalid choice");
	            }
	        }
	    }
}
