import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

/**
 * creates and populates the Catalogue object from movies.txt.
 * 
 * SDD:
 * - load_data(Path): Catalogue
 * - save_data(Path, Catalogue): void
 * 
 * SRS:
 * - On malformed lines: warn, skip, continue.
 * - If moives.txt does not exist: print error and quit program.
 */

public class MoviesReader {
    public Catalogue load_data(Path path) throws IOException {
        Catalogue catalogue = new Catalogue();

        if (!Files.exists(path)) {
            throw new IOException("movies.txt not found at: " + path.toAbsolutePath());
        }

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line = br.readLine(); // header
            if (line == null) {
                System.err.println("Warning: movies.txt is empty.");
                return catalogue;
            }

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                Movie movie = parse_movie_line(line);
                if (movie != null) {
                    catalogue.add_movie(movie);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading movies.txt: " + e.getMessage());
            System.exit(1);
        }

        return catalogue;
    }

    public void save_data(Path path, Catalogue catalogue) {
        try (java.io.PrintWriter out = new java.io.PrintWriter(Files.newBufferedWriter(path))) {
            out.println("movie_id,title,director,year,genres,avg_rating,num_ratings");
            for (Movie m : catalogue.browse()) {
                String genres = join_genres(m.get_genres());

                out.printf("%d,%s,%s,%d,%s,%.1f,%d%n", m.get_id(), m.get_title(), m.get_director(), m.get_year(), genres, m.get_avg_rating(), m.get_num_ratings());
            }
        } catch (IOException e) {
            System.err.println("Error writing movies file: " + e.getMessage());
        }

    }

    private Movie parse_movie_line(String line) {
        String[] parts = line.split(",", -1);

        if (parts.length != 7) {
            System.err.println("Warning: malformed movie line (expected 7 fields): " + line);
            return null;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            String title = parts[1].trim();
            String director = parts[2].trim();
            int year = Integer.parseInt(parts[3].trim());
            Set<Genre> genres = parse_genres(parts[4].trim());
            double avgRating = Double.parseDouble(parts[5].trim());
            int numRatings = Integer.parseInt(parts[6].trim());

            return new Movie(id, title, director, year, genres, avgRating, numRatings);
        } catch (Exception e) {
            System.err.println("Warning: invalid movie row skipped: " + line);
            return null;
        }
    }

    private Set<Genre> parse_genres(String field) {
        Set<Genre> set = new HashSet<>();

        if (field.isEmpty()) {
            return set;
        }

        String[] tokens = field.split(";");
        for (String t : tokens) {
            try {
                set.add(Genre.fromString(t));
            } catch (Exception e) {
                System.err.println("Warning: Invalid genre '" + t + "'. Skipping.");
            }
        }

        return set;
    }

    private String join_genres(Set<Genre> genres) {
        if (genres == null || genres.isEmpty()) {
            return "";
        }

        StringBuilder k = new StringBuilder();
        boolean first = true;

        for (Genre g : genres) {
            if (!first) {
                k.append(";");
            }
            first = false;
            k.append(g.toString());
        }

        return k.toString();
    }
}
