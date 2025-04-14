package com.techelevator.vee;

import com.techelevator.vee.model.*;
import com.techelevator.vee.model.transportation.CarTransportation;
import com.techelevator.vee.model.transportation.RentalCarTransportation;
import com.techelevator.vee.model.transportation.TicketedTransportation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class VacationExpenseEstimatorViewTest {
    /**     WARNING!!
     *      the order that items are queued mimics the
     *      prompts shown by the view. changing either one
     *      will cause tests to fail.
     */

    private ConsoleMock console;
    private VacationExpenseEstimatorView view;

    @BeforeEach
    public void setup() {
        console = new ConsoleMock();
        view = new VacationExpenseEstimatorView(console);
    }

    @Test
    public void whenActivitiesArePresent_displayThem() {
        // arrange
        String[] descriptions = {"activity 1", "activity 2"};

        // act
        view.displayActivityDescriptions(descriptions);

        // assert
        assertArrayEquals(descriptions, console.bulletedItems.toArray(), "list contents differ from expected");
    }

    @Test
    public void whenThereAreNoActivities_printNoActivityMessage() {
        // arrange
        String[] descriptions = new String[0];

        // act
        view.displayActivityDescriptions(descriptions);

        // assert
        assertEquals(0, console.bulletedItems.size(), "there should be no standard message");
        assertEquals(1, console.capturedErrorMessages.size(), "there should be one error message");
    }

    @Test
    public void givenInputFromUser_setDestination() {
        // arrange
        final String destination = "destination-1";
        console.stringPromptQueue.add(destination);
        final Vacation vacation = new Vacation();

        // act
        view.promptToUpdateDestination(vacation);

        // assert
        assertEquals(destination, vacation.getDestination(), "destination is wrong");
    }

    @Test
    public void  whenNoInputFromUser_leaveDestination() {
        // arrange
        final String expected = "destination-1";
        console.stringPromptQueue.add("");
        final Vacation vacation = new Vacation();
        vacation.setDestination(expected);

        // act
        view.promptToUpdateDestination(vacation);

        // assert
        assertEquals(expected, vacation.getDestination(), "destination is wrong");
    }

    @Test
    public void givenInputFromUser_setVacationDates() {
        // arrange
        final LocalDate departDate = LocalDate.now();
        final LocalDate returnDate = departDate.plusDays(1);
        console.localDatePromptQueue.add(departDate);
        console.localDatePromptQueue.add(returnDate);
        final Vacation vacation = new Vacation();

        // act
        view.promptToUpdateVacationDates(vacation);

        // assert
        final TravelDates actual = new TravelDates();
        actual.setDepartAndReturn(departDate, returnDate);
        assertEquals(actual.toString(), vacation.getDates().toString(), "travel dates are wrong");
        assertEquals(0, console.capturedErrorMessages.size(), "there should be no error message");
    }

    @Test
    public void whenDatesAreReversed_generateErrorMessage() {
        // arrange
        final LocalDate departDate = LocalDate.now();
        final LocalDate returnDate = departDate.minusDays(1);
        console.localDatePromptQueue.add(departDate);
        console.localDatePromptQueue.add(returnDate);
        final Vacation vacation = new Vacation();

        // act
        view.promptToUpdateVacationDates(vacation);

        // assert
        assertEquals(1, console.capturedErrorMessages.size(), "there should be one error message");
    }

    @Test
    public void whenUserInputIsAvailable_setTravelers() {
        // arrange
        final int adultCount = 1;
        final int childrenCount = 2;
        final int seniorCount = 3;
        console.integerPromptQueue.add(adultCount);
        console.integerPromptQueue.add(childrenCount);
        console.integerPromptQueue.add(seniorCount);
        final Vacation vacation = new Vacation();

        // act
        view.promptToUpdateTravelers(vacation);

        // assert
        assertEquals(adultCount, vacation.getTravelers().getAdultCount(), "adult count is wrong");
        assertEquals(childrenCount, vacation.getTravelers().getChildCount(), "children count is wrong");
        assertEquals(seniorCount, vacation.getTravelers().getSeniorCount(), "senior count is wrong");
    }

    @Test
    public void whenPartialUserInputIsAvailable_setTravelers() {
        // arrange
        final int adultCount = 1;
        console.integerPromptQueue.add(adultCount);
        console.integerPromptQueue.add(Integer.MIN_VALUE); // child count
        console.integerPromptQueue.add(Integer.MIN_VALUE); // senior count
        final Vacation vacation = new Vacation();

        // act
        view.promptToUpdateTravelers(vacation);

        // assert
        assertEquals(adultCount, vacation.getTravelers().getAdultCount(), "adult count is wrong");
        assertEquals(0, vacation.getTravelers().getChildCount(), "children count is wrong");
        assertEquals(0, vacation.getTravelers().getSeniorCount(), "senior count is wrong");
    }

    @Test
    public void whenUserInputIsAvailable_setLodging() {
        // arrange
        final String description = "hotel";
        final BigDecimal costPerNight = BigDecimal.TEN;
        console.stringPromptQueue.add(description);
        console.bigDecimalPromptQueue.add(costPerNight);
        final TravelDates period = buildForDuration(1);

        // act
        final Lodging lodging = view.promptForLodging(period);

        // assert
        assertEquals(description, lodging.getDescription(), "description is wrong");
        assertEquals(costPerNight, lodging.getCostPerNight(), "cost is wrong");
    }

    @Test
    public void whenLodgingIsSkipped_returnNull() {
        // arrange
        final String description = "";
        console.stringPromptQueue.add(description);
        final TravelDates period = new TravelDates();
        period.setDepartAndReturn(LocalDate.now(), LocalDate.now().plusDays(1));

        // act
        final Lodging lodging = view.promptForLodging(period);

        // assert
        assertNull(lodging, "no lodging should be returned");
    }

    @Test
    public void whenUserInputIsAvailable_buildMealPlan() {
        // arrange
        final int mealsPerDay = 2;
        final BigDecimal costPerMealPerPerson = BigDecimal.TEN;
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        console.integerPromptQueue.add(mealsPerDay);
        console.bigDecimalPromptQueue.add(costPerMealPerPerson);

        // act
        final MealPlan plan = view.promptForMealPlan(period, travelers);

        // assert
        assertEquals(period.toString(), plan.getVacationDates().toString(), "travel period is wrong");
        assertEquals(travelers.toString(), plan.getDiners().toString(), "diners is wrong");
        assertEquals(mealsPerDay, plan.getMealsPerDay(), "number of meals is wrong");
        assertEquals(costPerMealPerPerson, plan.getAverageMealCostPerPerson(), "cost is wrong");
    }

    @Test
    public void whenNoMealCount_returnNoPlan() {
        // arrange
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        console.integerPromptQueue.add(Integer.MIN_VALUE);

        // act
        final MealPlan plan = view.promptForMealPlan(period, travelers);

        // assert
        assertNull(plan, "no plan should be returned");
    }

    @Test
    public void whenNoMealCost_returnNoPlan() {
        // arrange
        final int mealsPerDay = 2;
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        console.integerPromptQueue.add(mealsPerDay);
        console.bigDecimalPromptQueue.add(ConsoleMock.NULL_BIGDECIMAL);

        // act
        final MealPlan plan = view.promptForMealPlan(period, travelers);

        // assert
        assertNull(plan, "no plan should be returned");
    }

    @Test
    public void whenUserInputIsAvailable_AddActivityWithFixedCost() {
        // arrange
        final Vacation vacation = new Vacation();
        final String description = "activity-description";
        final BigDecimal fixedCost = BigDecimal.TEN;
        console.stringPromptQueue.add(description);
        console.yesNoPromptQueue.add(false); // no per-person cost
        console.bigDecimalPromptQueue.add(fixedCost);

        // act
        final Activity activity = view.promptForActivity(vacation);

        // assert
        assertNotNull(activity, "an activity should be built");
        assertEquals(description, activity.getDescription(), "description is wrong");
        assertNotNull(activity.getParticipants(), "travelers should be linked");
        assertEquals(fixedCost, activity.getFixedCost(), "cost is wrong");

    }

    @Test
    public void doNotAllowDuplicateActivityDescriptions() {
        // arrange
        final Vacation vacation = new Vacation();
        final String description = "activity-description";
        final Activity activity = new Activity(vacation.getTravelers(), description);
        vacation.addActivity(activity);
        console.stringPromptQueue.add(description);
        console.stringPromptQueue.add(""); // stop the input loop

        // act
        final Activity newActivity = view.promptForActivity(vacation);

        // assert
        assertNull(newActivity, "no activity should be created");
        assertEquals(1, console.capturedErrorMessages.size(), "error message should be returned");
    }

    @Test
    public void whenUserInputIsAvailable_AddActivityWithSeparateAdultChildAndSeniorCosts() {
        // arrange
        final Vacation vacation = new Vacation();
        final String description = "activity-description";
        final BigDecimal adultCost = BigDecimal.valueOf(100.00);
        final BigDecimal seniorCost = BigDecimal.TEN;
        final BigDecimal childCost = BigDecimal.ONE;

        console.stringPromptQueue.add(description);
        console.yesNoPromptQueue.add(true); // per-person cost
        console.bigDecimalPromptQueue.add(adultCost);
        console.yesNoPromptQueue.add(true); // separate child and senior costs
        console.bigDecimalPromptQueue.add(childCost);
        console.bigDecimalPromptQueue.add(seniorCost);
        console.bigDecimalPromptQueue.add(ConsoleMock.NULL_BIGDECIMAL); // no fixed costs

        // act
        final Activity activity = view.promptForActivity(vacation);

        // assert
        assertNotNull(activity, "an activity should be built");
        assertEquals(adultCost, activity.getCostPerAdult(), "adult cost is wrong");
        assertEquals(childCost, activity.getCostPerChild(), "child cost is wrong");
        assertEquals(seniorCost, activity.getCostPerSenior(), "senior cost is wrong");
    }

    @Test
    public void whenRemovingActivities_noExistingActivitiesShowsMessage() {
        // arrange
        final String[] activityDescriptions = new String[0];

        // act
        final String result = view.promptToRemoveActivity(activityDescriptions);

        // assert
        assertNull(result, "no description was selected");
        assertEquals(1, console.capturedErrorMessages.size(), "an error message should be displayed");
    }

    @Test
    public void whenUserInputIsProvided_selectTheActivityToRemove() {
        // arrange
        final String activityDescription = "activity-description";
        final String[] activityDescriptions = {activityDescription};
        console.menuSelectionPromptQueue.add(activityDescription);

        // act
        final String result = view.promptToRemoveActivity(activityDescriptions);

        // assert
        assertEquals(activityDescription, result, "description was selected");
        assertEquals(0, console.capturedErrorMessages.size(), "no error messages should be displayed");
    }

    @Test
    public void whenUserInputIsAvailable_canAddCar() {
        // arrange
        final String expectedDescription = "Your own car";
        final double distance = 100.0;
        final double mpg = 2.50;
        final BigDecimal fuelCostPerGal = BigDecimal.ONE;
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        final String carOption = "Driving your own car";
        console.menuSelectionPromptQueue.add(carOption);
        console.doublePromptQueue.add(distance);
        console.bigDecimalPromptQueue.add(fuelCostPerGal);
        console.doublePromptQueue.add(mpg);

        // act
        final CarTransportation car = (CarTransportation) view.promptForTransportation(period, travelers);

        // assert
        assertEquals(expectedDescription, car.getDescription(), "description is wrong");
        assertEquals(distance, car.getMiles(), 0.01, "expected distance is wrong");
        assertEquals(fuelCostPerGal, car.getFuelCostPerGallon(), "fuel cost is wrong");
        assertEquals(mpg, car.getMpgEstimate(), 0.01, "expected mpg is wrong");
    }

    @Test
    public void whenUserInputIsAvailable_canAddRentalCar() {
        // arrange
        final String rentalCarOption = "Renting a car";
        final String expectedDescription = "rental-car-description";
        final BigDecimal costPerDay = BigDecimal.TEN;
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        final double distance = 100.0;
        final double mpg = 2.50;
        final BigDecimal fuelCostPerGal = BigDecimal.ONE;
        final int mileagePerDay = 25;
        final BigDecimal mileageOverageCharge = BigDecimal.ONE;
        console.menuSelectionPromptQueue.add(rentalCarOption);
        console.stringPromptQueue.add(expectedDescription);
        console.bigDecimalPromptQueue.add(costPerDay);
        console.doublePromptQueue.add(distance);
        console.bigDecimalPromptQueue.add(fuelCostPerGal);
        console.doublePromptQueue.add(mpg);
        console.yesNoPromptQueue.add(false); // no unlimited mileage
        console.integerPromptQueue.add(mileagePerDay);
        console.bigDecimalPromptQueue.add(mileageOverageCharge);

        // act
        final RentalCarTransportation rental = (RentalCarTransportation) view.promptForTransportation(period, travelers);

        // assert
        assertEquals(expectedDescription, rental.getDescription(), "description is wrong");
        assertEquals(costPerDay, rental.getCostPerDay(), "cost per day is wrong");
        assertEquals(distance, rental.getMiles(), 0.01, "expected distance is wrong");
        assertEquals(fuelCostPerGal, rental.getFuelCostPerGallon(), "fuel cost is wrong");
        assertEquals(mpg, rental.getMpgEstimate(), 0.01, "expected mpg is wrong");
        assertFalse(rental.getUnlimitedMiles(), "unlimited mileage is wrong");
        assertEquals(mileagePerDay, rental.getMilesAllowedPerDay(), "mileage allowance is wrong");
        assertEquals(mileageOverageCharge, rental.getCostPerExtraMile(), "mileage overage is wrong");

    }

    @Test
    public void whenUserInputIsAvailable_addTicketedTransportation() {
        // arrange
        final String ticketedTransportationOption = "By ticketed transportation (plane, train, etc.)";
        final TravelDates period = buildForDuration(1);
        final TravelGroup travelers = new TravelGroup(1, 2, 3);
        final String description = "ticketed-description";
        final BigDecimal adultCost = BigDecimal.TEN;
        final boolean noSeparateCostForChildrenAndSeniors = false;
        final boolean includeRentalCar = true;
        final String rentalDescription = "rental-description";
        final BigDecimal costPerDay = BigDecimal.TEN;
        final double distance = 100.0;
        final double mpg = 2.50;
        final BigDecimal fuelCostPerGal = BigDecimal.ONE;
        final boolean unlimitedMileage = true;

        console.menuSelectionPromptQueue.add(ticketedTransportationOption);
        console.stringPromptQueue.add(description);
        console.bigDecimalPromptQueue.add(adultCost);
        console.yesNoPromptQueue.add(noSeparateCostForChildrenAndSeniors);
        console.yesNoPromptQueue.add(includeRentalCar);
        console.stringPromptQueue.add(rentalDescription);
        console.bigDecimalPromptQueue.add(costPerDay);
        console.doublePromptQueue.add(distance);
        console.bigDecimalPromptQueue.add(fuelCostPerGal);
        console.doublePromptQueue.add(mpg);
        console.yesNoPromptQueue.add(unlimitedMileage); // no unlimited mileage

        // act
        final TicketedTransportation tt = (TicketedTransportation) view.promptForTransportation(period, travelers);

        // assert
        assertEquals(description, tt.getDescription(), "description is wrong");
        assertEquals(adultCost, tt.getCostPerAdult(), "cost is wrong");
        assertNotNull(tt.getRentalCar(), "rental car is not present");

    }

    private TravelDates buildForDuration(int duration) {
        final TravelDates period = new TravelDates();
        period.setDepartAndReturn(LocalDate.now(), LocalDate.now().plusDays(duration));
        return period;
    }
}
