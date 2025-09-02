import java.util.*;

public class StringTokenizerFrequencyDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = scanner.nextLine();

        // Use StringTokenizer to split sentence into words
        StringTokenizer tokenizer = new StringTokenizer(sentence, " ");
        // Frequency table using HashMap
        HashMap<String, Integer> frequencyMap = new HashMap<>();

        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken().toLowerCase(); // case-insensitive
            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        }

        // Display frequency table
        System.out.println("\nWord Frequency Table:");
        System.out.println("----------------------");
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
