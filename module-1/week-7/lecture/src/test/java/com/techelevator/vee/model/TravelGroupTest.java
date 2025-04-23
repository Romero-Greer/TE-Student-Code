package com.techelevator.vee.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TravelGroupTest {

    @Test
    public void travelGroupDefaultsToOneAdult() {

        // act
        final TravelGroup group = new TravelGroup();

        // assert
        assertEquals(1, group.getAdultCount(), "adult count is wrong");
        assertEquals(0, group.getChildCount(), "child count is wrong");
        assertEquals(0, group.getSeniorCount(), "senior count is wrong");
    }

    @Test
    public void whenConvertingToAString_singleCountsAreCorrect() {
        // arrange
        final TravelGroup group = new TravelGroup(1, 1, 1);

        // act
        final String description = group.toString();

        // assert
        assertTrue(description.contains("1 adult"), "adult description is not correct");
        assertFalse(description.contains("1 adults"), "adult description is not correct");
        assertTrue(description.contains("1 senior"), "senior description is not correct");
        assertFalse(description.contains("1 seniors"), "senior description is not correct");
        assertTrue(description.contains("1 child"), "child description is not correct");
    }

    @Test
    public void whenConvertingToAString_pluralCountsAreCorrect() {
        // arrange
        final TravelGroup group = new TravelGroup(2, 3, 4);

        // act
        final String description = group.toString();

        // assert
        assertTrue(description.contains("2 adults"), "adult description is not correct");
        assertTrue(description.contains("4 seniors"), "senior description is not correct");
        assertTrue(description.contains("3 children"), "child description is not correct");
    }

    @Test
    public void whenInitialized_totalCountIsCorrect() {
        // arrange
        final int adults = 1;
        final int children = 2;
        final int seniors = 3;
        final TravelGroup group = new TravelGroup(adults, children, seniors);

        // act
        final int totalTravelers = group.getTravelerCount();

        // assert
        assertEquals(adults + children + seniors, totalTravelers, "traveler count is wrong");
    }

    @Test
    public void whenSerialized_canDeserialize() {
        // arrange
        final TravelGroup original = new TravelGroup(1, 2, 3);

        // act
        final TravelGroup copy = new TravelGroup(0, 0, 0);
        copy.initializeFromXml(original.getInnerXml());

        // assert
        assertEquals(original.getAdultCount(), copy.getAdultCount(), "adult count is wrong");
        assertEquals(original.getChildCount(), copy.getChildCount(), "child count is wrong");
        assertEquals(original.getSeniorCount(), copy.getSeniorCount(), "senior count is wrong");
    }

}
