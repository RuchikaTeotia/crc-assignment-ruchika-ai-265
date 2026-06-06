import java.util.Scanner;

public class StringCompression {

    public static String compressString(String str) {
        String result = "";

        int count = 1;

        for (int i = 0; i < str.length(); i++) {

            // Check next character
            if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                // Add character + count
                result = result + str.charAt(i) + count;
                count = 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Convert to lowercase (optional)
        input = input.toLowerCase();

        String compressed = compressString(input);

        System.out.println("Compressed String: " + compressed);

        sc.close();
    }
}