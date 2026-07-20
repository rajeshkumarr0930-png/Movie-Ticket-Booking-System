package model;

public class Movie {

    private String movieId;
    private String movieName;
    private String language;
    private int duration;

    public Movie(String movieId, String movieName, String language, int duration) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.duration = duration;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getLanguage() {
        return language;
    }

    public int getDuration() {
        return duration;
    }
}