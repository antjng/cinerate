import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
public class Catalogue {
    private Map<Integer, Movie> movieMap;

    public Catalogue() {
        this.movieMap = new HashMap<>();
    }

    public void add_movie(Movie m) {
        movieMap.put(m.get_id(), m);
    }

    public Collection<Movie> browse() {
        return movieMap.values();
    }

    public Movie get_movie_by_id(int id) {
        return movieMap.get(id);
    }

    public int size() {
        return movieMap.size();
    }
}
