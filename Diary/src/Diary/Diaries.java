package Diary;
import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {
        Diary diary = new Diary(username, password);

        diaries.add(diary);
    }

    public Diary findByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }
        return null;
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);

        if (diary != null && diary.isPasswordCorrect(password)) {
            diaries.remove(diary);
        }
    }


}
