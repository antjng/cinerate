package milestone2.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.io.TempDir;

import milestone2.MyRatingsReader;
import milestone2.RatingManager;
import milestone2.UserRating;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class MyRatingsReaderTest {

  @TempDir
  Path tempDir;

      @Test
    public void testMyRatingsReaderWithFileNotFound() {
      MyRatingsReader reader = new MyRatingsReader();

      Path missing = tempDir.resolve("File not found");

      RatingManager manager = reader.load_data(missing);

      Assertions.assertEquals(0, manager.get_all().size());
      Assertions.assertTrue(Files.exists(missing));
    }

    @Test
    public void testMyRatingsReaderWithEmptyFile() {

    }

    @Test
    public void testParseRatingLineWithExpectedInput() {
      // MyRatingsReader reader = new MyRatingsReader();

      // String line = "15,3.0,2024-10-26";
      
      

    }

    @Test
    public void testParseRatingLineWithMalformedRatingLine() {

    }

    @Test
    public void testParseRatingLineWithInvalidRating() {

    }

    @Test
    public void testParseRatingLineWithInvalidTimestamp() {

    }

}
