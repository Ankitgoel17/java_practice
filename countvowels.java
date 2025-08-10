import java.util.Scanner;

public class countvowels {
    public static void main(String[] args) {
        // Create a Scanner object for reading input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a string
        System.out.println("Enter a string:");
        String input = scanner.nextLine();

        // Count the number of vowels in the input string
        int vowelCount = countVowels(input);

        // Display the number of vowels
        System.out.println("Number of vowels: " + vowelCount);
    }

    // Method to count the number of vowels in a string
    public static int countVowels(String str) {
        int count = 0;
        String vowels = "AEIOUaeiou"; // String containing all vowels

        // Loop through each character in the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Check if the character is a vowel
            if (vowels.indexOf(ch) != -1) {
                count++;
            }
        }

        return count;
    }
}
