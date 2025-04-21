package com.techelevator.vee.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LodgingTest {

    private final TravelDates duration = new TravelDates();

    public LodgingTest() {
        final LocalDate departDate = LocalDate.now().plusDays(1);
        final LocalDate returnDate = departDate.plusDays(2);
        this.duration.setDepartAndReturn(departDate, returnDate);
    }

    @Test
    public void whenNoCostPerNight_TotalIsZero() {
        // arrange
        final Lodging lodging = new Lodging(this.duration);

        // act
        final BigDecimal totalCost = lodging.getTotalCost();

        // assert
        assertEquals(BigDecimal.ZERO, totalCost, "the final cost should be zero");
    }

    @Test
    public void whenNightlyCostIsSet_TotalIsCalculated() {
        // arrange
        final Lodging lodging = new Lodging(this.duration, "unit test lodging", BigDecimal.TEN);

        // act
        final BigDecimal totalCost = lodging.getTotalCost();

        // assert
        final BigDecimal expected = BigDecimal.TEN.multiply(BigDecimal.valueOf(duration.getNumberOfDays()));
        assertEquals(expected, totalCost, "the final cost should be zero");
    }

    @Test
    public void whenRetrievingDetails_allPartsArePresent() {
        // arrange
        final Lodging lodging = new Lodging(this.duration, "unit test lodging", BigDecimal.TEN);

        // act
        final String detailDescription = lodging.getCostDetails();

        // assert
        final String expected = String.format("%d nights at $%s per night.",
                this.duration.getNumberOfDays(),
                lodging.getCostPerNight());
        assertEquals(expected, detailDescription, "detail description is wrong");
    }

    @Test
    public void whenSerialized_canDeserialized() {
        // arrange
        final Lodging lodging = new Lodging(this.duration, "unit test lodging", BigDecimal.TEN);

        // act
        final Lodging copy = new Lodging(this.duration);
        copy.initializeFromXml(lodging.getInnerXml());

        // assert
        assertEquals(lodging.getDescription(), copy.getDescription(), "description is wrong");
        assertEquals(lodging.getCostPerNight(), copy.getCostPerNight(), "cost/night is wrong");
    }
}
