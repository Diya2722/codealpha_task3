import java.util.*;

public class NaiveBayesClassifier {

    private Map<String, Map<String, Integer>> wordCount = new HashMap<>();
    private Map<String, Integer> classCount = new HashMap<>();
    private Set<String> vocabulary = new HashSet<>();

    public void train(Map<String, List<String>> data) {

        for (String category : data.keySet()) {

            classCount.put(category, data.get(category).size());
            wordCount.put(category, new HashMap<>());

            for (String sentence : data.get(category)) {

                String[] words = sentence.split(" ");

                for (String word : words) {

                    vocabulary.add(word);

                    Map<String, Integer> counts = wordCount.get(category);
                    counts.put(word, counts.getOrDefault(word, 0) + 1);
                }
            }
        }
    }

    public String predict(String input) {

        if (input == null || input.trim().isEmpty()) {
            return "unknown";
        }

        String[] words = input.split(" ");
        double maxScore = Double.NEGATIVE_INFINITY;
        String bestCategory = "unknown";  // default value

        for (String category : classCount.keySet()) {

            double score = Math.log(classCount.get(category));
            Map<String, Integer> counts = wordCount.get(category);

            for (String word : words) {

                int count = counts.getOrDefault(word, 0) + 1;
                score += Math.log(count);
            }

            if (score > maxScore) {
                maxScore = score;
                bestCategory = category;
            }
        }

        return bestCategory;
    }
}