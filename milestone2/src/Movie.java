import java.util.Set;
import java.util.HashSet;
import java.util.Collections;

public class Movie {
    private String title;
    private String director;
    private int id;
    private int year;
    private Set<Genre> genres;
    private double avg_rating;
    private int num_ratings;
    
    public Movie(int id, String title, String director, int year, Set<Genre> genres, double avg_rating, int num_ratings) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be empty");
        }
        if (director == null || director.trim().isEmpty()) {
            throw new IllegalArgumentException("Director cannot be empty");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("Movie id must be positive");
        }
        if (genres == null || genres.isEmpty()) {
            throw new IllegalArgumentException("Movie must have at least one genre");
        }
        if (avg_rating < 0.0 || avg_rating > 5.0) {
            throw new IllegalArgumentException("Average rating must be in [0, 5]");
        }
        if (num_ratings < 0) {
            throw new IllegalArgumentException("Number of ratings cannot be negative");
        }

        this.id = id;
        this.title = title;
        this.director = director;
        this.year = year;
        this.genres = Collections.unmodifiableSet(new HashSet<>(genres));
        this.avg_rating = avg_rating;
        this.num_ratings = num_ratings;
    }

    public String get_title(){
        return title;
    }

    public String get_director() {
        return director;
    }

    public int get_id() {
        return id;
    }

    public int get_year() {
        return year;
    }

    public Set<Genre> get_genres() {
        return genres;
    }

    public double get_avg_rating() {
        return avg_rating;
    }

    public int get_num_ratings() {
        return num_ratings;
    }
}
