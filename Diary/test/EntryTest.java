import Diary.Entry;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EntryTest {

    @Test
    public void testThatEntryCanBeCreated() {
        Entry entry = new Entry(1, "My First Entry", "Today was great");

        assertNotNull(entry);
    }

    @Test
    public void testThatEntryHasAnId() {
        Entry entry = new Entry(1, "My First Entry", "Today was great");

        assertEquals(1, entry.getId());
    }

    @Test
    public void testThatEntryHasTitle() {
        Entry entry = new Entry(1, "My First Entry", "Today was great");

        assertEquals("My First Entry", entry.getTitle());
    }

    @Test
    public void testThatEntryHasBody() {
        Entry entry = new Entry(1, "My First Entry", "Today was great");

        assertEquals("Today was great", entry.getBody());
    }

    @Test
    public void testThatEntryHasDateCreated() {
        Entry entry = new Entry(1, "My First Entry", "Today was great");

        assertNotNull(entry.getDateCreated());
    }
}
