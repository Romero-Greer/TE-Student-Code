package com.techelevator.vee;

import com.techelevator.util.BasicFileStorage;
import com.techelevator.util.exception.FileStorageException;
import com.techelevator.vee.model.Vacation;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class VacationStorageTest {

    @Test
    public void canStoreVacation() throws FileStorageException {
        // arrange
        final Vacation vacation = new Vacation();
        final StringStorage backingStore = new StringStorage();
        final VacationStorage storage = new VacationStorage(backingStore);
        final String filename = "target-vacation-file";

        // act
        storage.writeVacationToFile(vacation, filename);

        // assert
        final String fileContent = backingStore.content.get(filename);
        assertTrue(fileContent.length() > 0, "no content was written");
        assertTrue(fileContent.startsWith("<vacation>"), "unexpected root element");
    }

    @Test
    public void whenRestoringFromEmptyFile_throw() throws FileStorageException {

        // arrange
        final StringStorage backingStore = new StringStorage();
        final VacationStorage storage = new VacationStorage(backingStore);
        String filename = "doesnotexist";
        backingStore.content.put(filename, "");

        try {
            // act
            final Vacation copy = storage.readVacationFromFile(filename);
            fail("Expected readVacationFromFile() when restoring from empty file to throw FileStorageException, but it didn't throw any exception");
        } catch (FileStorageException e) {
            // assert : expected FileStorageException
        } catch (Exception e) {
            fail("Expected readVacationFromFile() when restoring from empty file to throw FileStorageException, but threw a different exception");
        }
    }

    @Test
    public void canRestoreFromStorage() throws FileStorageException {
        // arrange
        final Vacation vacation = new Vacation();
        vacation.setDestination("storage-unit-tests");
        final StringStorage backingStore = new StringStorage();
        final VacationStorage storage = new VacationStorage(backingStore);
        final String filename = "target-vacation-file";

        // act
        storage.writeVacationToFile(vacation, filename);
        final Vacation copy = storage.readVacationFromFile(filename);

        // assert
        assertNotNull(copy, "vacation was not restored");
        assertEquals(vacation.getDestination(), copy.getDestination(), "restored content may be wrong");
    }

    static class StringStorage implements BasicFileStorage {

        public Map<String, String> content = new HashMap<>();

        @Override
        public void writeContentsToFile(String contents, String filename) throws FileStorageException {
            content.put(filename, contents);
        }

        @Override
        public String readContentsOfFile(String filename) throws FileStorageException {
            return content.get(filename);
        }
    }

}
