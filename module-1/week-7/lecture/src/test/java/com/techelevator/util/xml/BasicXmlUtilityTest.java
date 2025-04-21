package com.techelevator.util.xml;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BasicXmlUtilityTest {

    @Test
    public void makeOpeningTag() {
        // arrange
        final String tagName = "vacation";
        final String openingTag = "<vacation>";

        // act
        final String tag = BasicXmlUtility.makeOpeningTag(tagName);

        // assert
        assertEquals(openingTag, tag, "the tag is not correct");
    }

    @Test
    public void makeClosingTag() {
        // arrange
        final String tagName = "vacation";
        final String closingTag = "</vacation>";

        // act
        final String tag = BasicXmlUtility.makeClosingTag(tagName);

        // assert
        assertEquals(closingTag, tag, "the tag is not correct");
    }
}
