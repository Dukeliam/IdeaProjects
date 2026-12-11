import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        OneButton button = new OneButton();

        System.out.println("Welcome to One Button Device");
        System.out.println("Current Device State: " + button.getCurrentState());

        while(true) {
            System.out.println("Press ENTER to click button or type EXIT");

            String command = input.nextLine();

            switch(command.toLowerCase()) {
                case "" -> {
                    button.click();
                    System.out.println("Current Device State: " + button.getCurrentState());
                }
                case "exit" -> {
                    System.out.println("Device shut down");
                    return;
                }

                default -> System.out.println("Invalid");
            }
        }




    }
}