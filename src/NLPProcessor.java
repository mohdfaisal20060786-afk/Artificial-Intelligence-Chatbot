import java.util.*;

public class NLPProcessor {

    private static final Set<String> STOPWORDS = new HashSet<>(
        Arrays.asList(
            "what", "is", "the", "a", "an", "are",
            "am", "i", "you", "your", "me", "my",
            "do", "does", "can", "could", "how",
            "tell", "please", "about", "to", "of",
            "in", "on", "for", "and", "with"
        )
    );

    // Text cleaning
    public static String cleanText(String text) {

        return text.toLowerCase()
                   .replaceAll("[^a-z0-9\\s]", " ")
                   .replaceAll("\\s+", " ")
                   .trim();
    }

    // Tokenization and stopword removal
    public static Set<String> extractKeywords(String text) {

        Set<String> words = new HashSet<>();

        String cleaned = cleanText(text);

        if (cleaned.isEmpty()) {
            return words;
        }

        String[] tokens = cleaned.split("\\s+");

        for (String token : tokens) {

            if (!STOPWORDS.contains(token) && token.length() > 1) {
                words.add(stem(token));
            }
        }

        return words;
    }

    // Basic suffix-based stemming
    private static String stem(String word) {

        if (word.length() > 6 && word.endsWith("ing")) {
            return word.substring(0, word.length() - 3);
        }

        if (word.length() > 5 && word.endsWith("ed")) {
            return word.substring(0, word.length() - 2);
        }

        if (word.length() > 5 && word.endsWith("es")) {
            return word.substring(0, word.length() - 2);
        }

        if (word.length() > 4 && word.endsWith("s")) {
            return word.substring(0, word.length() - 1);
        }

        return word;
    }

    // Keyword matching score
    public static double calculateScore(
        String userMessage,
        String question,
        String keywords
    ) {

        Set<String> userWords = extractKeywords(userMessage);

        Set<String> faqWords = extractKeywords(question);

        faqWords.addAll(extractKeywords(keywords));

        if (userWords.isEmpty()) {
            return 0;
        }

        int matches = 0;

        for (String word : userWords) {

            if (faqWords.contains(word)) {
                matches++;
            }
        }

        return (double) matches / userWords.size();
    }
}