import Diary.Diary;
import Diary.Entry;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    @Test
    public void testThatDairyCanBeCreated() {
        Diary diary = new Diary("Dukeliam", "1234");

        assertNotNull(diary);
    }

    @Test
    public void testThatNewDiaryIsUnlocked() {
        Diary diary = new Diary("Dukeliam", "1234");

        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("Dukeliam", "1234");

        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked() {
        Diary diary = new Diary("Dukeliam", "1234");

        diary.lockDiary();
        diary.unlockDiary();

        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanVerifyCorrectPassword() {
        Diary diary = new Diary("williams", "1234");

        assertTrue(diary.isPasswordCorrect("1234"));
    }

    @Test
    public void testThatDiaryCanCreateEntry() {
        Diary diary = new Diary("Dukeliam", "1234");

        diary.createEntry("My First Entry", "Today was great");

        Entry entry = diary.findEntryById(1);

        assertNotNull(entry);
        assertEquals("My First Entry", entry.getTitle());
        assertEquals("Today was great", entry.getBody());
    }

    @Test
    public void testThatDiaryReturnsNullWhenEntryDoesNotExist() {
        Diary diary = new Diary("Dukeliam", "1234");

        Entry entry = diary.findEntryById(100);

        assertNull(entry);
    }

    @Test
    public void testThatDiaryCanStoreMultipleEntries() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("First Entry", "This is my first entry");
        diary.createEntry("Second Entry", "This is my second entry");

        Entry firstEntry = diary.findEntryById(1);
        Entry secondEntry = diary.findEntryById(2);

        assertNotNull(firstEntry);
        assertNotNull(secondEntry);
    }

    @Test
    public void testThatDiaryCanUpdateEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("First Entry", "My first body");

        diary.updateEntry(1, "Updated Entry", "My updated body");

        Entry entry = diary.findEntryById(1);

        assertEquals("Updated Entry", entry.getTitle());
        assertEquals("My updated body", entry.getBody());
    }

    @Test
    public void testThatDiaryCanDeleteEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("First Entry", "My first body");

        diary.deleteEntry(1);

        assertNull(diary.findEntryById(1));
    }

    @Test
    public void testThatEntryIdsRemainUniqueAfterDeletingAnEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("First Entry", "First body");
        diary.createEntry("Second Entry", "Second body");

        diary.deleteEntry(1);

        diary.createEntry("Third Entry", "Third body");

        Entry entry = diary.findEntryById(3);

        assertNotNull(entry);
        assertEquals("Third Entry", entry.getTitle());
    }

    @Test
    public void testThatLockedDiaryCannotCreateEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.lockDiary();

        diary.createEntry("My Entry", "This should not be saved");

        assertNull(diary.findEntryById(1));
    }

    @Test
    public void testThatLockedDiaryCannotUpdateEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("Original Title", "Original Body");

        diary.lockDiary();

        diary.updateEntry(1, "New Title", "New Body");

        Entry entry = diary.findEntryById(1);

        assertEquals("Original Title", entry.getTitle());
        assertEquals("Original Body", entry.getBody());
    }

    @Test
    public void testThatLockedDiaryCannotDeleteEntry() {
        Diary diary = new Diary("williams", "1234");

        diary.createEntry("My First Entry", "Original Body");

        diary.lockDiary();

        diary.deleteEntry(1);

        assertNotNull(diary.findEntryById(1));
    }

}
