package io;
import java.util.Scanner;

public class InputReader {
    private final Scanner sc = new Scanner(System.in);

    public int getIntInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine());
                if (val >= min && val <= max) return val;
            } catch (Exception _) { }
            System.out.println("Invalid input. Try again.");
        }
    }
}
