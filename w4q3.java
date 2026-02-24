import java.util.Scanner;

public class w4q3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the text:");
        String text = sc.nextLine();

        // Count words
        String[] words = text.trim().split("\\s+");
        int wordCount = words.length;

        // Count sentences (. ! ?)
        int sentenceCount = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '.' || ch == '!' || ch == '?') {
                sentenceCount++;
            }
        }

        // Count 'e' and 'z'
        int eCount = 0;
        int zCount = 0;

        text = text.toLowerCase(); // convert to lowercase

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'e') {
                eCount++;
            }
            if (text.charAt(i) == 'z') {
                zCount++;
            }
        }

        // Output
        System.out.println("Number of words: " + wordCount);
        System.out.println("Number of sentences: " + sentenceCount);
        System.out.println("Number of 'e': " + eCount);
        System.out.println("Number of 'z': " + zCount);

        sc.close();
    }
}

