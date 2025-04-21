package com.techelevator.util.xml;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BasicXmlParserTest {

    private static final String TEST_XML =
        "<vacation><destination>\nHawaii\n</destination>\n<adultCount>\n2\n</adultCount>\n" +
        "<cost>\n2198.99\n</cost>\n<approved>\ntrue\n</approved>\n" +
            "<unlimitedMiles>\nfalse\n</unlimitedMiles>\n<departOn>\n2022-05-01\n</departOn>\n</vacation>";

    @Test
    public void hasElement() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        // act
        final boolean foundElement = parser.hasElement(elementName);

        // assert
        assertTrue(foundElement, "element not found");
    }

    @Test
    public void hasElement_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final boolean foundElement = parser.hasElement(elementName);

        // assert
        assertFalse(foundElement, "element should not be found");
    }

    @Test
    public void getStringContent() {
        // arrange
        final String expected = "Hawaii";
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        // act
        final String actual = parser.getStringContent(elementName);

        // assert
        assertEquals(expected, actual, "destination value is wrong");
    }

    @Test
    public void getStringContent_elementNotFound() {
        // arrange
        final String expected = null;
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final String actual = parser.getStringContent(elementName);

        // assert
        assertEquals(expected, actual, "nonExistent should have an empty value");
    }

    @Test
    public void getIntegerContent() {
        // arrange
        final int expected = 2;
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "adultCount";

        // act
        final int actual = parser.getIntegerContent(elementName);

        // assert
        assertEquals(expected, actual, "adultCount value is wrong");
    }

    @Test
    public void getIntegerContent_elementWrongType() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        try {
            // act
            parser.getIntegerContent(elementName);
            fail("Expected getIntegerContent() with wrong element type to throw NumberFormatException, but it didn't throw any exception");
        } catch (NumberFormatException e) {
            // assert : expected NumberFormatException
        } catch (Exception e) {
            fail("Expected getIntegerContent() with wrong element type to throw NumberFormatException, but threw a different exception");
        }
    }

    @Test
    public void getIntegerContent_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final Integer actual = parser.getIntegerContent(elementName);

        // assert
        assertNull(actual, "Integer value for non-existent element should be null");
    }

    @Test
    public void getDoubleContent() {
        // arrange
        final Double expected = 2198.99;
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "cost";

        // act
        final Double actual = parser.getDoubleContent(elementName);

        // assert
        assertEquals(expected, actual, "cost value is wrong");
    }

    @Test
    public void getDoubleContent_elementWrongType() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        try {
            // act
            parser.getDoubleContent(elementName);
            fail("Expected getDoubleContent() with wrong element type to throw NumberFormatException, but it didn't throw any exception");
        } catch (NumberFormatException e) {
            // assert : expected NumberFormatException
        } catch (Exception e) {
            fail("Expected getDoubleContent() with wrong element type to throw NumberFormatException, but threw a different exception");
        }
    }

    @Test
    public void getDoubleContent_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final Double actual = parser.getDoubleContent(elementName);

        // assert
        assertNull(actual, "Double value for non-existent element should be null");
    }

    @Test
    public void getBooleanContent() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementNameUnlimitedMiles = "unlimitedMiles";
        final String elementNameApproved = "approved";

        // act
        final boolean unlimitedMilesValue = parser.getBooleanContent(elementNameUnlimitedMiles);
        final boolean approvedValue = parser.getBooleanContent(elementNameApproved);

        // assert
        assertFalse(unlimitedMilesValue, "expected unlimitedMiles to be false");
        assertTrue(approvedValue, "expected approved to be true");
    }

    @Test
    public void getBooleanContent_elementWrongType() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        try {
            // act
            parser.getBooleanContent(elementName);
            fail("Expected getBooleanContent() with wrong element type to throw IllegalArgumentException, but it didn't throw any exception");
        } catch (IllegalArgumentException e) {
            // assert : expected IllegalArgumentException
        } catch (Exception e) {
            fail("Expected getBooleanContent() with wrong element type to throw IllegalArgumentException, but threw a different exception");
        }
    }

    @Test
    public void getBooleanContent_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final Boolean actual = parser.getBooleanContent(elementName);

        // assert
        assertNull(actual, "Boolean value for non-existent element should be null");
    }

    @Test
    public void getDateContent() {
        // arrange
        final LocalDate expected = LocalDate.parse("2022-05-01");
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "departOn";

        // act
        final LocalDate actual = parser.getDateContent(elementName);

        // assert
        assertEquals(expected, actual, "departOn value is wrong");
    }

    @Test
    public void getDateContent_elementWrongType() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        try {
            // act
            parser.getDateContent(elementName);
            fail("Expected getDateContent() with wrong element type to throw DateTimeParseException, but it didn't throw any exception");
        } catch (DateTimeParseException e) {
            // assert : expected DateTimeParseException
        } catch (Exception e) {
            fail("Expected getDateContent() with wrong element type to throw DateTimeParseException, but threw a different exception");
        }
    }

    @Test
    public void getDateContent_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final LocalDate actual = parser.getDateContent(elementName);

        // assert
        assertNull(actual, "LocalDate value for non-existent element should be null");
    }

    @Test
    public void getBigDecimalContent() {
        // arrange
        final BigDecimal expected = new BigDecimal("2198.99");
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "cost";

        // act
        final BigDecimal actual = parser.getBigDecimalContent(elementName);

        // assert
        assertEquals(expected, actual, "cost value is wrong");
    }

    @Test
    public void getBigDecimalContent_elementWrongType() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "destination";

        try {
            // act
            parser.getBigDecimalContent(elementName);
            fail("Expected getBigDecimalContent() with wrong element type to throw NumberFormatException, but it didn't throw any exception");
        } catch (NumberFormatException e) {
            // assert : expected NumberFormatException
        } catch (Exception e) {
            fail("Expected getBigDecimalContent() with wrong element type to throw NumberFormatException, but threw a different exception");
        }
    }

    @Test
    public void getBigDecimalContent_elementNotFound() {
        // arrange
        final BasicXmlParser parser = getParser(TEST_XML);
        final String elementName = "nonExistent";

        // act
        final BigDecimal actual = parser.getBigDecimalContent(elementName);

        // assert
        assertNull(actual, "BigDecimal value for non-existent element should be null");
    }

    private BasicXmlParser getParser(String xml) {
        return new BasicXmlParser(xml);
    }
}
