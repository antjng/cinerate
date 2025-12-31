package milestone2.tests;

import milestone2.RatingManager;
import milestone2.UserRating;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDate;

public class RatingManagerTest {
    @Test
    public void testRatingManagerSetRatingWithExpectedInput() {
        RatingManager rm = new RatingManager();
        UserRating ur = new UserRating(1, 5, LocalDate.parse("2025-01-01"));

        rm.set_rating(1, ur);
        
        Assertions.assertTrue(rm.has_rating(1));
        Assertions.assertEquals(ur, rm.get_rating(1));
        Assertions.assertEquals(1, rm.size());
    }

    @Test
    public void testRatingManagerSetRatingWithInvalidRating() {
        RatingManager rm = new RatingManager();
        UserRating invalid_ur = new UserRating(1, -2, LocalDate.parse("2025-01-01"));

        rm.set_rating(1, invalid_ur);
        
        Assertions.assertEquals(invalid_ur, rm.get_rating(1));
    }
    
    @Test
    public void testRatingManagerSetRatingWithIDNotFound() {
        RatingManager rm = new RatingManager();
        UserRating ur = new UserRating(1, 2.5, LocalDate.parse("2025-01-01"));

        rm.set_rating(3000, ur);
        
        Assertions.assertTrue(rm.has_rating(3000));
    }

    @Test
    public void testRatingManagerSetRatingWithInvalidID() {
        RatingManager rm = new RatingManager();
        
        Assertions.assertFalse(rm.has_rating(-10));
    }

    @Test
    public void testRatingManagerGetRatingWithExpectedInput() {
        RatingManager rm = new RatingManager();
        UserRating ur = new UserRating(1, 2.5, LocalDate.parse("2025-01-01"));

        rm.set_rating(1, ur);
        
        Assertions.assertTrue(rm.has_rating(1));
    }

    @Test
    public void testRatingManagerHasRatingWithIDNotFound() {
        
    }

    @Test
    public void testRatingManagerHasRatingWithInvalidID() {
        
    }

}
