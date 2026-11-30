import Diary.Diaries;
import Diary.Diary;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {

    @Test
    public void testThatDiariesCanAddDiary() {
        Diaries diaries = new Diaries();

        diaries.add("DukeLiam", "1234");

        Diary diary = diaries.findByUsername("DukeLiam");

        assertNotNull(diary);
    }

    @Test
    public void testThatDiariesCanDeleteDiary() {
        Diaries diaries = new Diaries();

        diaries.add("DukeLiam", "1234");

        diaries.delete("DukeLiam", "1234");

        assertNull(diaries.findByUsername("DukeLiam"));
    }

    @Test
    public void testThatDiariesCannotDeleteDiaryWithWrongPassword() {
        Diaries diaries = new Diaries();

        diaries.add("williams", "1234");

        diaries.delete("williams", "9999");

        Diary diary = diaries.findByUsername("williams");

        assertNotNull(diary);
    }

    @Test
    public void testThatDiariesReturnsNullWhenUsernameDoesNotExist() {
        Diaries diaries = new Diaries();

        Diary diary = diaries.findByUsername("unknown");

        assertNull(diary);
    }

    @Test
    public void testThatDiariesCanManageMultipleDiaries() {
        Diaries diaries = new Diaries();

        diaries.add("Dukeliam", "1234");
        diaries.add("Kingz", "5678");

        Diary dukeliamDiary = diaries.findByUsername("Dukeliam");
        Diary kingzDiary = diaries.findByUsername("Kingz");

        assertNotNull(dukeliamDiary);
        assertNotNull(kingzDiary);

        assertTrue(dukeliamDiary.isPasswordCorrect("1234"));
        assertTrue(kingzDiary.isPasswordCorrect("5678"));
    }

    @Test
    public void testThatDeletingOneDiaryDoesNotDeleteAnother() {
        Diaries diaries = new Diaries();

        diaries.add("Dukeliam", "1234");
        diaries.add("Kingz", "5678");

        diaries.delete("Dukeliam", "1234");

        Diary dukeliamDiary = diaries.findByUsername("Williams");
        Diary kingzDiary = diaries.findByUsername("Kingz");

        assertNull(dukeliamDiary);
        assertNotNull(kingzDiary);
    }
}