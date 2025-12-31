import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * SDD:
 * - recommend(k: int = 5)
 * - build_profile(ratings: Collection<UserRating>, movies:
 * - Method: score(m: Movie)
 * - Method: setCatalogue(catalogue: Catalogue)
 * - Method: setUsrRatingManager(rm: RatingManager)
 */

public class RecommendationEngine {
    private Catalogue catalogue;
    private RatingManager ratingManager;

    private double i = 0.1; // for log(numRatings)
    private double j = 0.8; // weight on user score vs database score

    public RecommendationEngine() {
    }

    public void setCatalogue(Catalogue catalogue) {
        this.catalogue = catalogue;
    }

    public void setUsrRatingManager(RatingManager ratingManager) {
        this.ratingManager = ratingManager;
    }

    // profile[g] = sum over ratings r (r - 2.5) for movies with genre g
    public Map<Genre, Double> build_profile(Collection<UserRating> ratings) {
        if (catalogue == null) {
            throw new IllegalStateException("Catalogue must be set before building profile.");
        }

        Map<Genre, Double> profile = new HashMap<Genre, Double>();

        // initializing each genre's value to 0
        for (Genre g : Genre.values()){       
            profile.put(g, 0.0);
        }
        for (UserRating r : ratings) {
             double rating = r.get_rating() - 2.5;
             int id = r.get_movie_id();

             // get corresponding movie object m based on id here
            Movie m = catalogue.get_movie_by_id(id);
            if (m == null) { // rating corresponds to movie not in catalogue.
                continue;
            }

             for (Genre g : m.get_genres()) {
                double oldRating = profile.get(g);
                profile.put(g, oldRating + rating);
             }
        }
        return profile;
    }

    // overall scores for all unrated movies
    public Map<Movie, Double> find_overall_scores() {
        if (catalogue == null || ratingManager == null) {
            throw new IllegalStateException("Catalogue and RatingManager must be set before scoring.");
        }
        Map<Movie, Double> overallScores = new HashMap<Movie, Double>();
        Map<Genre, Double> profile = build_profile(ratingManager.get_all());

        for (Movie m : catalogue.browse()) {
            if (ratingManager.has_rating(m.get_id())) { // skip any movie that has already been rated.
                continue;
            }

            double usr_weight = score(m, profile);
            double db_weight = popularity_score(m);
            double total = overall_score(usr_weight, db_weight);

            overallScores.put(m,total);
        }

        return overallScores;
    }

    // contentScore(m) = avg of profile[g] over all g in m.genres
    private double score(Movie m, Map<Genre, Double> profile) {
        double sum = 0.0;
        int count = 0;

        for (Genre g : m.get_genres()) {
            sum += profile.get(g);
            count += 1;
        }

        return sum / count;
    }

    private double popularity_score(Movie m) {
        return m.get_avg_rating() + i * Math.log(1.0 + m.get_num_ratings());
    }

    private double overall_score(double userScore, double popularityScore) {
        return j * userScore + (1.0 - j) * popularityScore;
    }

    public List<Movie> recommend(int k) {
        Map<Movie, Double> scoreMap = find_overall_scores();
        List<Map.Entry<Movie, Double>> entries = new ArrayList<>(scoreMap.entrySet());
        entries.sort(Comparator.<Map.Entry<Movie, Double>>comparingDouble(Map.Entry::getValue).reversed().thenComparing(e -> e.getKey().get_title()));

        List<Movie> result = new ArrayList<>();
        int lim = Math.min(k, entries.size());
        for (int i = 0; i < lim; i++) {
            result.add(entries.get(i).getKey());
        }

        return result;
    }
}