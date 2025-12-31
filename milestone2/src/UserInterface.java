import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Catalogue catalogue;
    private RatingManager ratingManager;
    private RecommendationEngine recommender;
    private Scanner scanner;
    private boolean running;
    private MyRatingsReader ratingsReader;

    public UserInterface(Catalogue catalogue, RatingManager ratingManager, RecommendationEngine recommender) {
        this.catalogue = catalogue;
        this.ratingManager = ratingManager;
        this.recommender = recommender;
        this.scanner = new Scanner(System.in);
        this.running = true;
        this.ratingsReader = new MyRatingsReader();
        this.recommender.setCatalogue(catalogue);
        this.recommender.setUsrRatingManager(ratingManager);
    }

    public void start() {
        System.out.println("---------- Movie Recommendation System ----------");
        System.out.println(
                "Loaded " + catalogue.browse().size() + " movies and " + ratingManager.get_all().size() + " ratings.");

        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleBrowse();
                    break;
                case "2":
                    handleRate();
                    break;
                case "3":
                    handleRecommendations();
                    break;
                case "4":
                    help();
                    break;
                case "5":
                    quit();
                    break;
                default:
                    System.out.println("Invalid options. Try again.");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n ----------Main Menu ----------");
        System.out.println("1. Browse movies");
        System.out.println("2. Rate a movie");
        System.out.println("3. Get recommendations");
        System.out.println("4. Help");
        System.out.println("5. Quit");
        System.out.print("Choose an option (1-5): ");
    }

    public void quit() {
        System.out.println("quitting program");
        running = false;
        scanner.close();
    }

    public void help() {
        System.out.println("---------- Help ----------");
        System.out.println("\n What is this program?");
        System.out.println(
                "This is a movie recommendation system that suggests movies you might enjoy based on movies you've already watched and rated.");

        System.out.println("\nHow to use:");
        System.out.println("Input the number corresponding with the menu option you'd like to use.");

        System.out.println("\nMenu option explanations:");
        System.out.println("1. Browse Movies");
        System.out.println("- Shows you all the available movies in the system");
        System.out.println(
                "- Shows ID, Title, Director, Year, Genres, Average Rating, and Number of Votes for each movie.");
        System.out.println("- Use this to find movie IDs for rating");

        System.out.println("\n2. Rate a Movie");
        System.out.println("- Rate any movie in the system on a scale of 0-5");
        System.out.println("- Needs the movie's ID");
        System.out.println("- You can update your rating anytime by rating the same movie again");

        System.out.println("\n3. Get Recommendations");
        System.out.println("- Shows you movies you might like based on your ratings");
        System.out.println("- If you haven't rated any movies yet, it will show popular movies");
        System.out.println("- The more movies you rate, the better the recommendations");

        System.out.println("\n4. Help");
        System.out.println("- Shows this help guide");

        System.out.println("\n5. Quit");
        System.out.println("- Safely exits the program");
    }

    public void handleRecommendations() {
        System.out.println("---------- Get Recommendations ----------");
        System.out.print("Number of movies to recommend (press enter for default): ");
        String input = scanner.nextLine().trim();
        int k;
        if (input.isEmpty()) {
            k = 5;
        } else {
            try {
                k = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid value.");
                return;
            }
        }

        if (k < 0) {
            throw new IllegalStateException("Must enter a positive value.");
        }
        List<Movie> recommendations = recommender.recommend(k);

        for (Movie m : recommendations) {
            System.out.println(m.get_title());
        }
    }

    public void handleBrowse() {
        System.out.println("\n ---------- Browse Movies ----------");
        Collection<Movie> movies = catalogue.browse();

        if (movies.isEmpty()) {
            System.out.println("No available movies.");
            return;
        }
        System.out.printf("%-4s %-40s %-20s %-6s %-30s %-4s %-4s%n", "ID", "Title", "Director", "Year", "Genres", "Avg",
                "Num");

        for (Movie movie : movies) {
            String genres = String.join(", ", movie.get_genres().stream()
                    .map(Genre::toString)
                    .toArray(String[]::new));

            System.out.printf("%-4d %-40s %-20s %-6d %-30s %-4.1f %-4d%n",
                    movie.get_id(),
                    movie.get_title(),
                    movie.get_director(),
                    movie.get_year(),
                    genres,
                    movie.get_avg_rating(),
                    movie.get_num_ratings());
        }

        System.out.println("Total movies: " + movies.size());
    }

    public void handleRate() {
        System.out.println("---------- Rate a Movie ----------");
        System.out.print("Enter Movie ID: ");
        String id_input = scanner.nextLine().trim();

        int movie_id;

        try {
            movie_id = Integer.parseInt(id_input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid movie ID.");
            return;
        }

        Movie movie = catalogue.get_movie_by_id(movie_id);

        if (movie == null) {
            System.out.println("No movie found with ID " + movie_id);
            return;
        }

        double rating;

        while (true) {
            System.out.print("Enter a rating from 0-5: ");
            String rating_input = scanner.nextLine().trim();

            try {
                rating = Double.parseDouble(rating_input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid rating, enter a number between 0 and 5: ");
                continue;
            }

            if (rating < 0.0 || rating > 5.0) {
                System.out.println("Rating must be between 0 and 5.");
                continue;
            }
            break;
        }

        UserRating newRating = new UserRating(movie_id, rating, LocalDate.now());

        boolean updating = ratingManager.has_rating(movie_id);

        ratingManager.set_rating(movie_id, newRating);

        ratingsReader.save_data(Path.of("milestone2/data/my_ratings.txt"), ratingManager);

        if (updating) {
            System.out.println("Updated your rating for \"" + movie.get_title() + "\" to " + rating + ".");
        } else {
            System.out.println("Rated \"" + movie.get_title() + "\" as " + rating + ".");
        }
    }

}
