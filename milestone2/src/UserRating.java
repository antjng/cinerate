import java.time.LocalDate;
public class UserRating {
    private int movie_id;
    private double rating;
    private LocalDate timestamp;

    public UserRating(int movie_id, double rating, LocalDate timestamp) {
        this.movie_id = movie_id;
        this.rating = rating;
        this.timestamp = timestamp;
    }

    public int get_movie_id() {
        return movie_id;
    }

    public double get_rating() {
        return rating;
    }

    public LocalDate get_timestamp() {
        return timestamp;
    }
}
