package com.techelevator.vee.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ActivityTest {

    @Test
    public void whenThereIsOnlyAFixedCost_returnIt() {

        // arrange
        final TravelGroup group = new TravelGroup();
        final Activity activity = new Activity(group, "unit test activity");
        activity.setFixedCost(BigDecimal.TEN);
        activity.setCostPerPerson(BigDecimal.ZERO);

        // act
        final BigDecimal total = activity.getTotalCost();

        // assert
        assertEquals(BigDecimal.TEN, total, "fixed cost is wrong");
    }

    @Test
    public void whenThereAreAttendeeCosts_returnTheTotal() {

        // arrange
        final TravelGroup group = new TravelGroup(1,1,1);
        final Activity activity = new Activity(group, "unit test activity");
        final BigDecimal oneHundred = BigDecimal.valueOf(100);
        activity.setCostPerAdult(oneHundred);
        activity.setCostPerChild(BigDecimal.TEN);
        activity.setCostPerSenior(BigDecimal.ONE);

        // act
        final BigDecimal total = activity.getTotalCost();

        // assert
        assertEquals(oneHundred.add(BigDecimal.TEN.add(BigDecimal.ONE)), total,
                "attendee totals are not calculated correctly");
    }

    @Test
    public void whenThereAreCosts_theyAppearInTheDetails() {

        // arrange
        final String attendeePattern = "%d at $%S each";

        final TravelGroup group = new TravelGroup(1,2,3);
        final Activity activity = new Activity(group, "unit test activity");
        final BigDecimal oneHundred = BigDecimal.valueOf(100);
        final BigDecimal oneThousand = BigDecimal.valueOf(1000);
        activity.setFixedCost(oneThousand);
        activity.setCostPerAdult(oneHundred);
        activity.setCostPerChild(BigDecimal.TEN);
        activity.setCostPerSenior(BigDecimal.ONE);

        // act
        final String details = activity.getCostDetails();

        // assert
        assertTrue(details.contains(String.format("Fixed cost of $%s", oneThousand)),
                "fixed cost is wrong");

        assertTrue(details.contains(String.format(attendeePattern, group.getAdultCount(), oneHundred)),
                "adult cost is wrong");

        assertTrue(details.contains(String.format(attendeePattern, group.getChildCount(), BigDecimal.TEN)),
                "child cost is wrong");

        assertTrue(details.contains(String.format(attendeePattern, group.getSeniorCount(), BigDecimal.ONE)),
                "senior cost is wrong");
    }

    @Test
    public void whenSerialized_canDeserialize() {

        // arrange
        final TravelGroup group = new TravelGroup(1,2,3);
        final Activity activity = new Activity(group, "persist activity");
        final BigDecimal oneHundred = BigDecimal.valueOf(100);
        final BigDecimal oneThousand = BigDecimal.valueOf(1000);
        activity.setFixedCost(oneThousand);
        activity.setCostPerAdult(oneHundred);
        activity.setCostPerChild(BigDecimal.TEN);
        activity.setCostPerSenior(BigDecimal.ONE);

        // act
        final String serializedContent = activity.getInnerXml();
        final Activity copy = new Activity(group);
        copy.initializeFromXml(serializedContent);

        // assert
        assertEquals(activity.getDescription(), copy.getDescription(), "description is wrong");
        assertEquals(activity.getFixedCost(), copy.getFixedCost(), "fixed cost is wrong");
        assertEquals(activity.getCostPerAdult(), copy.getCostPerAdult(), "adult cost is wrong");
        assertEquals(activity.getCostPerChild(), copy.getCostPerChild(), "child cost is wrong");
        assertEquals(activity.getCostPerSenior(), copy.getCostPerSenior(), "senior cost is wrong");
    }
}
