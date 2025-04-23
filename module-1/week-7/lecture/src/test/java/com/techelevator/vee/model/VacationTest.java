package com.techelevator.vee.model;

import com.techelevator.util.xml.BasicXmlBuilder;
import com.techelevator.vee.model.transportation.CarTransportation;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VacationTest {

    final Vacation vacation = new Vacation();
    final BigDecimal lodgingCostPerNight = BigDecimal.valueOf(10_000);
    final Lodging lodging;
    final BigDecimal averageMealCost = BigDecimal.valueOf(1000);
    final int expectedMealsPerDay = 3;
    final MealPlan mealPlan;
    final int expectedMileage = 100;
    final BigDecimal fuelCostPerGallon = BigDecimal.valueOf(2.99);
    final CarTransportation car;
    final Activity bumperCarsActivity;

    public VacationTest() {
        // arrange
        vacation.setDestination("vacation-unit-tests");
        vacation.getDates().setDepartAndReturn(LocalDate.now(), LocalDate.now().plusDays(2));
        vacation.getTravelers().setAdultCount(3);
        vacation.getTravelers().setChildCount(2);
        vacation.getTravelers().setSeniorCount(1);

        lodging = new Lodging(vacation.getDates(), "vacation-lodging", lodgingCostPerNight);
        vacation.setLodging(lodging);

        mealPlan = new MealPlan(vacation.getDates(), vacation.getTravelers(), expectedMealsPerDay, averageMealCost);
        vacation.setMealPlan(mealPlan);

        car = new CarTransportation(expectedMileage, fuelCostPerGallon);
        car.setDescription("vacation-transportation");
        vacation.setTransportation(car);

        bumperCarsActivity = new Activity(vacation.getTravelers(), "bumper cars");
        vacation.addActivity(bumperCarsActivity);
    }

    @Test
    public void thenTotalCostIsSumOfComponents() {
        // act
        final BigDecimal remainder = vacation.getTotalCost()
                .subtract(lodging.getTotalCost())
                .subtract(mealPlan.getTotalCost())
                .subtract(car.getTotalCost())
                .subtract(bumperCarsActivity.getCostPerAdult());

        // assert
        assertEquals(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP), remainder,
                "total cost is not the sum of the components");
    }

    @Test
    public void thenCostDetailsContainsAllComponents() {
        // act
        final String details = vacation.getCostDetails();

        // assert
        assertTrue(details.contains(lodging.getCostDetails()), "lodging details are missing");
        assertTrue(details.contains(mealPlan.getCostDetails()), "meal-plan details are missing");
        assertTrue(details.contains(car.getCostDetails()), "car details are missing");
        assertTrue(details.contains(bumperCarsActivity.getCostDetails()), "activity details are missing");
    }

    @Test
    public void whenSerialized_thenComponentsArePresent() {
        // arrange
        final BasicXmlBuilder builder = new BasicXmlBuilder();
        final String descriptionAsXml = builder
                .addElement("destination", vacation.getDestination())
                .build();

        // act
        final String xml = vacation.getInnerXml();

        // assert
        assertTrue(xml.contains(descriptionAsXml), "destination is wrong");
        assertTrue(xml.contains(vacation.getDates().getInnerXml()), "dates are wrong");
        assertTrue(xml.contains(vacation.getTravelers().getInnerXml()), "travelers are wrong");
        assertTrue(xml.contains(vacation.getLodging().getInnerXml()), "lodging is wrong");
        assertTrue(xml.contains(vacation.getMealPlan().getInnerXml()), "meal-plan is wrong");
        assertTrue(xml.contains(vacation.getTransportation().getInnerXml()), "car is wrong");
        assertTrue(xml.contains(bumperCarsActivity.getInnerXml()), "activity is wrong");
    }

    @Test
    public void whenSerialized_canDeserialize() {
        // act
        final Vacation copy = new Vacation();
        copy.initializeFromXml(vacation.getInnerXml());

        // assert
        assertEquals(vacation.getInnerXml(), copy.getInnerXml(), "the serialized contents differ");
    }
}
