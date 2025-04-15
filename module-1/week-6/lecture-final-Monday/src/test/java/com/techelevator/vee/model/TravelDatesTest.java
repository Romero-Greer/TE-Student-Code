package com.techelevator.vee.model;


import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TravelDatesTest {

    @Test
    public void whenDepartsIsNull_Throw() {
        // arrange
        final TravelDates travelDates = new TravelDates();

        try {
            // act
            travelDates.setDepartAndReturn(null, null);
            fail("Expected setDepartAndReturn() when departure date is null to throw IllegalArgumentException, but it didn't throw any exception");
        } catch (IllegalArgumentException e) {
            // assert : expected IllegalArgumentException
        } catch (Exception e) {
            fail("Expected setDepartAndReturn() when departure date is null to throw IllegalArgumentException, but threw a different exception");
        }
    }

    @Test
    public void whenReturnDateIsNull_Throw() {
        // arrange
        final TravelDates travelDates = new TravelDates();

        try {
            // act
            travelDates.setDepartAndReturn(LocalDate.now(), null);
            fail("Expected setDepartAndReturn() when return date is null to throw IllegalArgumentException, but it didn't throw any exception");
        } catch (IllegalArgumentException e) {
            // assert : expected IllegalArgumentException
        } catch (Exception e) {
            fail("Expected setDepartAndReturn() when return date is null to throw IllegalArgumentException, but threw a different exception");
        }
    }

    //Example: unit test expecting an exception to be thrown
    @Test
    public void whenReturnDateIsBeforeDepartDate_Throw() {
        // arrange
        final TravelDates travelDates = new TravelDates();

        try {
            // act
            travelDates.setDepartAndReturn(LocalDate.now().plusDays(1), LocalDate.now());
            fail("Expected setDepartAndReturn() when return date is before departure date to throw IllegalArgumentException, but it didn't throw any exception");
        } catch (IllegalArgumentException e) {
            // assert : expected IllegalArgumentException
        } catch (Exception e) {
            fail("Expected setDepartAndReturn() when return date is before departure date to throw IllegalArgumentException, but threw a different exception");
        }
    }

    @Test
    public void canCalculateDuration() {
        // arrange
        final int duration = 3;
        final LocalDate departs = LocalDate.now();
        final LocalDate returns = departs.plusDays(duration);
        final TravelDates travelDates = new TravelDates();
        travelDates.setDepartAndReturn(departs, returns);

        // act
        final int actualDuration = travelDates.getNumberOfDays();

        // assert
        assertEquals(duration, actualDuration, "duration is wrong");
    }

    @Test
    public void canRenderAsAString() {
        // arrange
        final int duration = 3;
        final LocalDate departs = LocalDate.now();
        final LocalDate returns = departs.plusDays(duration);
        final TravelDates travelDates = new TravelDates();
        travelDates.setDepartAndReturn(departs, returns);

        // act
        final String asString = travelDates.toString();

        // assert
        final String expected = String.format("%s - %s",
                departs.format(TravelDates.MONTH_DAY_YEAR_FORMAT),
                returns.format(TravelDates.MONTH_DAY_YEAR_FORMAT));
        assertEquals(expected, asString, "string representation is wrong");
    }


    @Test
    public void whenSerialized_canDeserialized() {
        // arrange
        final LocalDate departs = LocalDate.now();
        final LocalDate returns = departs.plusDays(1);
        final TravelDates original = new TravelDates();
        original.setDepartAndReturn(departs, returns);

        // act
        final TravelDates copy = new TravelDates();
        copy.initializeFromXml(original.getInnerXml());

        // assert
        assertEquals(original.toString(), copy.toString(), "copy is wrong");
    }

}
