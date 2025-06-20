package com.techelevator.projects.dao;

import com.techelevator.projects.model.Timesheet;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.util.Assert;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Time;
import java.time.LocalDate;
import java.util.List;

public class JdbcTimesheetDaoTest extends BaseDaoTest {

    private static final Timesheet TIMESHEET_1 = new Timesheet(1, 1, 1,
            LocalDate.parse("2021-01-01"), 1.0, true, "Timesheet 1");
    private static final Timesheet TIMESHEET_2 = new Timesheet(2, 1, 1,
            LocalDate.parse("2021-01-02"), 1.5, true, "Timesheet 2");
    private static final Timesheet TIMESHEET_3 = new Timesheet(3, 2, 1,
            LocalDate.parse("2021-01-01"), 0.25, true, "Timesheet 3");
    private static final Timesheet TIMESHEET_4 = new Timesheet(4, 2, 2,
            LocalDate.parse("2021-02-01"), 2.0, false, "Timesheet 4");

    private JdbcTimesheetDao dao;
    private Timesheet testTimesheet;


    @BeforeEach
    public void setup() {
        dao = new JdbcTimesheetDao(dataSource);
    }

    @Test
    public void getTimesheetById_with_valid_id_returns_correct_timesheet() {
        Timesheet timesheet = dao.getTimesheetById(1);
        assertTimesheetsMatch(TIMESHEET_1, timesheet);

        timesheet = dao.getTimesheetById(2);
        assertTimesheetsMatch(TIMESHEET_2, timesheet);
        //fail();
    }

    @Test
    public void getTimesheetById_with_invalid_id_returns_null_timesheet() {
        Timesheet timesheet = dao.getTimesheetById(99);
        assertNull(timesheet);
        //fail();
    }

    @Test
    public void getTimesheetsByEmployeeId_with_valid_employee_id_returns_list_of_timesheets_for_employee() {
        List<Timesheet> timesheets = dao.getTimesheetsByEmployeeId(1);
        assertEquals(2, timesheets.size());
        assertTimesheetsMatch(TIMESHEET_1, timesheets.get(0));
        assertTimesheetsMatch(TIMESHEET_2, timesheets.get(1));

        timesheets = dao.getTimesheetsByEmployeeId(2);
        assertEquals(2, timesheets.size());
        assertTimesheetsMatch(TIMESHEET_3, timesheets.get(0));
        assertTimesheetsMatch(TIMESHEET_4, timesheets.get(1));

        //fail();
    }

    @Test
    public void getTimesheetsByEmployeeId_with_invalid_employee_id_returns_empty_list_of_timesheets() {
        List<Timesheet> timesheets = dao.getTimesheetsByEmployeeId(3);
        assertEquals(0, timesheets.size());
        //fail();
    }

    @Test
    public void getTimesheetsByProjectId_with_valid_project_id_returns_list_of_all_timesheets_for_project() {
        List<Timesheet> timesheets = dao.getTimesheetsByProjectId(1);
        assertEquals(3, timesheets.size());
        assertTimesheetsMatch(TIMESHEET_1, timesheets.get(0));
        assertTimesheetsMatch(TIMESHEET_2, timesheets.get(1));
        assertTimesheetsMatch(TIMESHEET_3, timesheets.get(2));
        // fill in the test details here
    }

    @Test
    public void getTimesheetsByProjectId_with_invalid_project_id_returns_empty_list_of_timesheets() {
        List<Timesheet> timesheets = dao.getTimesheetsByProjectId(99);
        assertEquals(0, timesheets.size());
        //fail();
    }

    @Test
    public void createTimesheet_creates_timesheet() {
        Timesheet newTimesheet = new Timesheet();
        //employee_id, project_id, date_worked, hours_worked, billable, description
        newTimesheet.setEmployeeId(2);
        newTimesheet.setProjectId(2);
        newTimesheet.setDateWorked(LocalDate.parse("2021-01-01"));
        newTimesheet.setBillable(true);
        newTimesheet.setDescription("Timesheet 5");
        Timesheet createdTimesheet = dao.createTimesheet(newTimesheet);
        assertNotNull(createdTimesheet);

        int newId = createdTimesheet.getTimesheetId();
        assertTrue(newId > 0);

        Timesheet retrievedTimesheet = dao.getTimesheetById(newId);
        assertTimesheetsMatch(createdTimesheet, retrievedTimesheet);

        //Timesheet createdTimesheet = dao.createTimesheet(testTimesheet)
        //fail();
        //Possible error could be that there is no Private instance of the Timesheet class created as "testTimesheet";
    }

    @Test
    public void updateTimesheet_updates_timesheet() {
        Timesheet timesheetUpdate = dao.getTimesheetById(1);

        timesheetUpdate.setDescription("Timesheet 1.0");
        timesheetUpdate.setHoursWorked(2.0);
        timesheetUpdate.setBillable(false);

        Timesheet updatedTimesheet = dao.updateTimesheet(timesheetUpdate);

        Timesheet retrievedTimesheet = dao.getTimesheetById(1);
        assertEquals(updatedTimesheet.getDescription(), retrievedTimesheet.getDescription());
        assertEquals(updatedTimesheet.getHoursWorked(), retrievedTimesheet.getHoursWorked());
        assertEquals(updatedTimesheet.isBillable(), retrievedTimesheet.isBillable());
        // fill in the test details here
    }

    @Test
    public void deleteTimesheetById_deletes_timesheet() {
        int affectedRows = dao.deleteTimesheetById(2);

        assertEquals(1, affectedRows);
        Timesheet retrievedTimesheet = dao.getTimesheetById(2);
        assertNull(retrievedTimesheet);
        //fail();
    }

    @Test
    public void getBillableHours_returns_correct_total() {
        double billableHours = dao.getBillableHours(2, 1);
        assertEquals(0.25, billableHours);

        billableHours = dao.getBillableHours(1,1);
        assertEquals(2.5, billableHours);

        /*billableHours = dao.getBillableHours(2, 2);
        assertEquals(2, billableHours);*/
        //fail();
    }

    private void assertTimesheetsMatch(Timesheet expected, Timesheet actual) {
        assertEquals(expected.getTimesheetId(), actual.getTimesheetId());
        assertEquals(expected.getEmployeeId(), actual.getEmployeeId());
        assertEquals(expected.getProjectId(), actual.getProjectId());
        assertEquals(expected.getDateWorked(), actual.getDateWorked());
        assertEquals(expected.getHoursWorked(), actual.getHoursWorked(), 0.001);
        assertEquals(expected.isBillable(), actual.isBillable());
        assertEquals(expected.getDescription(), actual.getDescription());
    }

}
