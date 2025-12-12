import java.util.Scanner;

public class GrammarChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        checkGrammar(sentence);
    }

    public static void checkGrammar(String sentence) {
        if (sentence.length() == 0) {
            System.out.println("❌ Sentence is empty.");
            return;
        }

        // Check if sentence starts with capital letter
        if (!Character.isUpperCase(sentence.charAt(0))) {
            System.out.println("⚠️ Sentence should start with a capital letter.");
        }

        // Check if sentence ends with proper punctuation
        char lastChar = sentence.charAt(sentence.length() - 1);
        if (lastChar != '.' && lastChar != '?' && lastChar != '!') {
            System.out.println("⚠️ Sentence should end with a punctuation mark (., ?, !).");
        }

        // Basic subject-verb check (very simplified)
        if (sentence.contains("He go") || sentence.contains("She go")) {
            System.out.println("❌ Use 'goes' instead of 'go' with He/She.");
        }

        System.out.println("✅ Grammar check complete.");
    }
}
