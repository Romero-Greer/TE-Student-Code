package com.techelevator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CigarPartyTest {
    private final CigarParty party = new CigarParty();
    @Test
    public void haveParty_should_return_successful_if_between_40_and_60_inclusive_cigars_not_weekend_or_over_40_inclusive_if_weekend() {
        assertTrue(party.haveParty(40,false));
        assertTrue(party.haveParty(60, false));
        assertFalse(party.haveParty(39, false));
        assertFalse(party.haveParty(61, false));
        assertTrue(party.haveParty(61, true));
        assertTrue(party.haveParty(40, true));
        assertFalse(party.haveParty(39, true));
    }
}
