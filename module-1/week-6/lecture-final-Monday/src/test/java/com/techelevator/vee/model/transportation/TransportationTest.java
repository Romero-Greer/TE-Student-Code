package com.techelevator.vee.model.transportation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransportationTest {

    @Test
    public void whenSerialized_canDeserialize() {
        // arrange
        final Wrapper original = new Wrapper();
        original.setDescription("unit-test-description");

        // act
        final Wrapper copy = new Wrapper();
        copy.initializeFromXml(original.getInnerXml());

        // assert
        assertEquals(original.getDescription(), copy.getDescription(),
                "description is not restored correctly");
    }


    private static class Wrapper extends Transportation {

        @Override
        public BigDecimal getTotalCost() {
            return null;
        }

        @Override
        public String getCostDetails() {
            return null;
        }
    }

}
