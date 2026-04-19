import java.util.Scanner;

public class NameEchoApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Welcome to the Name Echo Program ===");

        System.out.print("Please type your name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("You didn’t enter a name!");
        } else {
            String upper = name.toUpperCase();
            int length = name.length();

            System.out.println("\n--- Result ---");
            System.out.println("Hello, " + name + " 👋");
            System.out.println("Your name in uppercase: " + upper);
            System.out.println("Number of characters: " + length);
        }

        input.close();
    }
}