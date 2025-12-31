import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;

/**
 * create and init user rating data from my_ratings.txt, and write updated entries back to file.
 * 
 * SDD:
 * - load_data(Path): RatingManager
 * - save_data(Path, RatingManager): void
 * 
 * SRS:
 * - if my_ratings.txt does not exists, create a blank one to use.
 * - malformed data: warn, skip, continue.
 * - ratings must be between 0 and 5, inclusive.
 */

public class MyRatingsReader {
    public RatingManager load_data(Path path) {
        RatingManager manager = new RatingManager();

        if (!Files.exists(path)) {
            System.out.println("No ratings file found. Creating new file.");
            try {
                create_blank_file(path);
            } catch (IOException e) {
                System.err.println("Warning: Could not create ratings file: " + e.getMessage());
            }
            return manager;
        }

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line = br.readLine(); 
            if (line == null) {
                System.out.println("Ratings file is empty.");
                return manager;
            }

            int lineNumber = 1;
            int loadedCount = 0;
            
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue;
                }

                UserRating rating = parse_rating_line(line);
                if (rating != null) {
                    manager.set_rating(rating.get_movie_id(), rating);
                    loadedCount++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading ratings file: " + e.getMessage());
        }

        return manager;
    }

    public void save_data(Path path, RatingManager manager) {
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(path))) {
            out.println("movie_id,rating,timestamp");

            Collection<UserRating> all = manager.get_all();

            for (UserRating rating : all) {
                int movieId = rating.get_movie_id();
                double value = rating.get_rating();
                String timestamp = rating.get_timestamp().toString();

                out.printf("%d,%.1f,%s%n", movieId, value, timestamp);
            }
        } catch (IOException e) {
                System.err.println("Warning: could not write ratings file at " + path.toString());
                System.err.println("Details: " + e.getMessage());
            }
        }
    
    private void create_blank_file(Path path) throws IOException {
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(path))) {
            out.println("movie_id,rating,timestamp");
        }
    }

    private UserRating parse_rating_line(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 3) {
            System.err.println("Warning: malformed rating line (expected 3 fields): " + line);
            return null;
        }

        try {
            int movieId = Integer.parseInt(parts[0].trim());
            double value = Double.parseDouble(parts[1].trim());
            String timestampRaw = parts[2].trim();

            if (value < 0.0 || value > 5.0) {
                System.err.println("Warning: rating out of range [0, 5] in line: " + line);
                return null;
            }

            LocalDate timestamp;
            try {
                timestamp = LocalDate.parse(timestampRaw);
            } catch (DateTimeParseException e) {
                System.err.println("Warning: invalid timestamp in ratings line: " + line);
                return null;
            }

            UserRating rating = new UserRating(movieId, value, timestamp);
            return rating;

        } catch (NumberFormatException e) {
            System.err.println("Warning: malformed numeric value in rating line: " + line);
            return null;
        }
    }
}
