package com.lendingcatalog;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Member;

import static org.junit.jupiter.api.Assertions.*;

public class MemberTest {
    @Test
    public void constructor_should_set_properties() {
        Members members = new Members("Arnold", "Palmer", "drinkMixIngredients.dat") {
        };

        assertEquals("Arnold", members.getFirstName ());
        assertEquals("Palmer", members.getLastName());
        assertEquals("drinkMixIngredients.dat", members.getFileName());
    }
}

