package Diary;
import java.util.ArrayList;
public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private ArrayList<Entry> entries = new ArrayList<>();
    private int nextEntryId = 1;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = false;
    }


    public boolean isLocked() {
        return isLocked;
    }

    public void lockDiary() {
        isLocked = true;
    }

    public void unlockDiary() {
        isLocked = false;
    }

    public void createEntry(String title, String body) {
        if (!isLocked) {
            Entry entry = new Entry(nextEntryId, title, body);

            entries.add(entry);
            nextEntryId++;
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }

        return null;
    }

    public void updateEntry(int id, String title, String body) {
        if (!isLocked) {
            Entry entry = findEntryById(id);

            if (entry != null) {
                entry.setTitle(title);
                entry.setBody(body);
            }
        }
    }

    public void deleteEntry(int id) {
        if (!isLocked) {
            Entry entry = findEntryById(id);

            if (entry != null) {
                entries.remove(entry);
            }
        }
    }

    public String getUsername() {
        return username;
    }

    public boolean isPasswordCorrect(String password) {
        return this.password.equals(password);
    }
}
