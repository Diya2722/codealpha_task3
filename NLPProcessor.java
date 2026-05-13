public class NLPProcessor {

    public String process(String input) {

        input = input.toLowerCase();                  // Convert to lowercase
        input = input.replaceAll("[^a-zA-Z ]", "");   // Remove punctuation
        input = input.trim();                         // Remove extra spaces

        return input;
    }
}