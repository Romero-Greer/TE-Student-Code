package com.techelevator.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class SystemInOutConsoleTest {


    @BeforeEach
    public void setup() {
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
    }

    @Test
    public void whenAnIntegerIsEntered_promptForIntegerReturnsIt() {
        //arrange
        prepareSystemIn("99\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        Integer result = sut.promptForInteger("prompt");
        //assert
        assertEquals(Integer.valueOf(99), result, "promptForInteger() returned wrong value");
    }

    @Test
    public void whenNonIntegersAreEntered_promptForIntegerKeepsTrying() {
        //arrange
        prepareSystemIn("test\n0.1\n999\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        Integer result = sut.promptForInteger("prompt");
        //assert
        assertEquals(Integer.valueOf(999), result, "promptForInteger() failed when invalid input was supplied");
    }

    @Test
    public void whenInputIsBlank_promptForIntegerReturnsNull() {
        //arrange
        prepareSystemIn("\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        Integer result = sut.promptForInteger("prompt");
        //assert
        assertNull(result, "promptForInteger() failed to return null for blank input");
    }

    @Test
    public void whenNumberIsEntered_correspondingMenuOptionIsReturned() {
        //arrange
        String[] options = {"first", "second", "third"};
        String[] expectedResults = {"third", "first", "second"};
        prepareSystemIn("3\n1\n2\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        String[] actualResults = new String[3];
        actualResults[0] = sut.getMenuSelection(options);
        actualResults[1] = sut.getMenuSelection(options);
        actualResults[2] = sut.getMenuSelection(options);
        //assert
        assertArrayEquals(expectedResults, actualResults, "getMenuSelection() returned the wrong option");
    }

    @Test
    public void whenNullIsNotAllowed_getMenuSelectionKeepsTrying() {
        //arrange
        String[] options = {"first", "second", "third"};
        prepareSystemIn("\n\n2\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        String result = sut.getMenuSelection(options, false);
        //assert
        assertEquals("second", result, "getMenuSelection() returned the wrong option");
    }

    @Test
    public void whenNullIsAllowedAndInputIsBlank_getMenuSelectionReturnsNull() {
        //arrange
        String[] options = {"first", "second", "third"};
        prepareSystemIn("\n\n2\n");
        SystemInOutConsole sut = new SystemInOutConsole();
        //act
        String result = sut.getMenuSelection(options, true);
        //assert
        assertNull(result, "getMenuSelection() failed to return null");
    }

    private void prepareSystemIn(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }

}
