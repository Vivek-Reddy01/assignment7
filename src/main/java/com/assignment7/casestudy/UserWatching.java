package com.assignment7.casestudy;

import java.time.LocalDate;

public class UserWatching {
	String userId;
	String movieId;
	int watchedMin;
	double completionPercent;
	double userRating;
	LocalDate watchedDate;
	public UserWatching(String userId, String movieId, int watchedMin, double completionPercent, double userRating,
			LocalDate watchedDate) {
		this.userId = userId;
		this.movieId = movieId;
		this.watchedMin = watchedMin;
		this.completionPercent = completionPercent;
		this.userRating = userRating;
		this.watchedDate = watchedDate;
	}
}
