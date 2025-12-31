import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            
            Path moviesPath = Paths.get("milestone2","data", "movies.txt");
            Path ratingsPath = Paths.get("milestone2", "data", "my_ratings.txt");

            // Path moviesPath = Paths.get("data", "movies.txt");
            // Path ratingsPath = Paths.get( "data", "my_ratings.txt");
            
            MoviesReader moviesReader = new MoviesReader();
            MyRatingsReader ratingsReader = new MyRatingsReader();

            Catalogue catalogue = moviesReader.load_data(moviesPath);
            RatingManager ratingManager = ratingsReader.load_data(ratingsPath);
            
            RecommendationEngine recommender = new RecommendationEngine();
            
            UserInterface ui = new UserInterface(catalogue, ratingManager, recommender);
            ui.start();

        } catch (Exception e) {
            System.err.println("Failed to start the system: " + e.getMessage());
            e.printStackTrace();
        }
    }
}