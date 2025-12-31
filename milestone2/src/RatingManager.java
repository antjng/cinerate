import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RatingManager {
    private Map <Integer, UserRating> ratings;

    public RatingManager(){
        this.ratings = new HashMap<>();
    }

    public void set_rating(int movieID, UserRating rating) {
        ratings.put(movieID, rating);
    }

    public Collection<UserRating> get_all() {
        return ratings.values();
    }

    public UserRating get_rating(int movieID) {
        return ratings.get(movieID);
    }

    public boolean has_rating(int movieID) {
        return ratings.containsKey(movieID);
    }

    public int size() {
        return ratings.size();
    }

}
