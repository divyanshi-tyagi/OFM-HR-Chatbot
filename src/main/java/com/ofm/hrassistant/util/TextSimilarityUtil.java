package com.ofm.hrassistant.util;

import org.apache.commons.text.similarity.LevenshteinDistance;

public class TextSimilarityUtil {

    private static final LevenshteinDistance levenshteinDistance =
            new LevenshteinDistance();

    /**
     * Calculate similarity percentage between two strings.
     *
     * Returns value between 0.0 and 1.0
     */
    public static double calculateSimilarity(String text1, String text2) {

        if (text1 == null || text2 == null) {
            return 0.0;
        }

        text1 = normalize(text1);
        text2 = normalize(text2);

        if (text1.isEmpty() || text2.isEmpty()) {
            return 0.0;
        }

        int distance = levenshteinDistance.apply(text1, text2);

        int maxLength = Math.max(text1.length(), text2.length());

        if (maxLength == 0) {
            return 1.0;
        }

        return 1.0 - ((double) distance / maxLength);
    }

    /**
     * Check if similarity is above threshold.
     */
    public static boolean isSimilar(
            String userQuestion,
            String faqQuestion,
            double threshold) {

        return calculateSimilarity(userQuestion, faqQuestion) >= threshold;
    }

    /**
     * Normalize text before comparison.
     */
    private static String normalize(String text) {

        return text.toLowerCase()
                .replaceAll("[^a-z0-9 ]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }
}