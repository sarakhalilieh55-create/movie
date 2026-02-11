package com.example.movie;

public class Movie {
    private String movieName;
    private String releaseDate;
    private String runningTime;
    private String summarize;

    public Movie() {}

    public Movie(String movieName, String releaseDate, String runningTime, String summarize) {
        this.movieName = movieName;
        this.releaseDate = releaseDate;
        this.runningTime = runningTime;
        this.summarize = summarize;
    }

    public String getMovieName() { return movieName; }
    public String getReleaseDate() { return releaseDate; }
    public String getRunningTime() { return runningTime; }
    public String getSummarize() { return summarize; }
}
