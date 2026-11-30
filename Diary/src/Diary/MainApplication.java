package Diary;

import java.util.Scanner;

public class MainApplication {

    private Diary diary;
    private Diaries diaries = new Diaries();
    private Scanner input;

    public static void main(String[] args) {
        MainApplication application = new MainApplication();

        application.startApplication();
    }

    public void startApplication() {
        initializeScanner();
        createDiary();

        int choice = 0;

        while (choice != 8) {
            displayMenu();

            choice = getChoice();

            handleChoice(choice);
        }
    }

    private void initializeScanner() {
        input = new Scanner(System.in);
    }

    private void createDiary() {
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        diaries.add(username, password);
        diary = diaries.findByUsername(username);

        print("Diary created successfully!");
    }

    private void displayMenu() {
        String menu = """
        ===== DIARY MENU =====

        1. Lock Diary
        2. Unlock Diary
        3. Create Entry
        4. View Entry
        5. Update Entry
        6. Delete Entry
        7. Create Another Diary
        8. Exit
        """;

        print(menu);
    }

    private int getChoice() {
        print("Choose an option: ");
        return input.nextInt();
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1 -> lockDiary();

            case 2 -> unlockDiary();

            case 3 -> createEntry();

            case 4 -> viewEntry();

            case 5 -> updateEntry();

            case 6 -> deleteEntry();

            case 7 -> createAnotherDiary();

            case 8 -> print("Thank you for using Diary Application!");

            default -> print("Invalid choice!");
        }
    }

    private void lockDiary() {
        diary.lockDiary();
        print("Diary locked successfully!");
    }

    private void unlockDiary() {

        input.nextLine();

        print("Enter password: ");
        String password = input.nextLine();

        if (diary.isPasswordCorrect(password)) {
            diary.unlockDiary();
            print("Diary unlocked successfully!");
        } else {
            print("Incorrect password!");
        }
    }

    public void print(String message) {
        System.out.println(message);
    }

    private void createEntry() {

        if (diary.isLocked()) {
            print("Diary is locked. Unlock it first!");
            return;
        }

        input.nextLine();

        print("Enter entry title: ");
        String title = input.nextLine();

        print("Enter entry body: ");
        String body = input.nextLine();

        diary.createEntry(title, body);

        print("Entry created successfully!");
    }

    private void viewEntry() {

        if (diary.isLocked()) {
            print("Diary is locked. Unlock it first!");
            return;
        }

        print("Enter Entry ID: ");
        int id = input.nextInt();

        Entry entry = diary.findEntryById(id);

        if (entry == null) {
            print("Entry not found!");
            return;
        }

        print("Title: " + entry.getTitle());
        print("Body: " + entry.getBody());
        print("Date Created: " + entry.getDateCreated());
    }

    private void updateEntry() {

        if (diary.isLocked()) {
            print("Diary is locked. Unlock it first!");
            return;
        }

        print("Enter Entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        Entry entry = diary.findEntryById(id);

        if (entry == null) {
            print("Entry not found!");
            return;
        }

        print("Enter new title: ");
        String title = input.nextLine();

        print("Enter new body: ");
        String body = input.nextLine();

        diary.updateEntry(id, title, body);

        print("Entry updated successfully!");
    }

    private void deleteEntry() {

        if (diary.isLocked()) {
            print("Diary is locked. Unlock it first!");
            return;
        }

        print("Enter Entry ID: ");
        int id = input.nextInt();

        Entry entry = diary.findEntryById(id);

        if (entry == null) {
            print("Entry not found!");
            return;
        }

        diary.deleteEntry(id);

        print("Entry deleted successfully!");
    }

    private void createAnotherDiary() {

        input.nextLine();

        print("Enter new username: ");
        String username = input.nextLine();

        if (diaries.findByUsername(username) != null) {
            print("Username already exists!");
            return;
        }

        print("Enter password: ");
        String password = input.nextLine();

        diaries.add(username, password);

        diary = diaries.findByUsername(username);

        print("New diary created successfully!");
    }
}