package com.ofm.hrassistant.service;

import com.ofm.hrassistant.model.FAQ;
import com.ofm.hrassistant.util.TextSimilarityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FaqService {

    @Autowired
    private JsonKnowledgeBaseService knowledgeBaseService;

    /**
     * Main method used to find the best answer.
     */
    public FAQ findBestMatch(String userQuestion) {

        if (userQuestion == null || userQuestion.trim().isEmpty()) {
            return null;
        }

        List<FAQ> faqs = knowledgeBaseService.getAllFaqs();

        // LEVEL 1 - EXACT MATCH
        FAQ exactMatch = findExactMatch(userQuestion, faqs);
        if (exactMatch != null) {
            return exactMatch;
        }

        // LEVEL 2 - KEYWORD MATCH
        FAQ keywordMatch = findKeywordMatch(userQuestion, faqs);
        if (keywordMatch != null) {
            return keywordMatch;
        }

        // LEVEL 3 - SIMILARITY MATCH
        FAQ similarityMatch = findSimilarityMatch(userQuestion, faqs);
        if (similarityMatch != null) {
            return similarityMatch;
        }

        // LEVEL 4 - FALLBACK
        return null;
    }

    /**
     * Exact Question Match
     */
    private FAQ findExactMatch(String userQuestion, List<FAQ> faqs) {

        String normalizedInput = normalize(userQuestion);

        for (FAQ faq : faqs) {

            if (normalize(faq.getQuestion())
                    .equals(normalizedInput)) {

                return faq;
            }
        }

        return null;
    }

    /**
     * Keyword Match
     */
    private FAQ findKeywordMatch(String userQuestion, List<FAQ> faqs) {

        String input = normalize(userQuestion);

        for (FAQ faq : faqs) {

            if (faq.getKeywords() == null) {
                continue;
            }

            for (String keyword : faq.getKeywords()) {

                if (input.contains(
                        normalize(keyword))) {

                    return faq;
                }
            }
        }

        return null;
    }

    /**
     * Similarity Match
     */
    private FAQ findSimilarityMatch(String userQuestion,
                                    List<FAQ> faqs) {

        FAQ bestMatch = null;
        double highestScore = 0.0;

        for (FAQ faq : faqs) {

            double score =
                    TextSimilarityUtil.calculateSimilarity(
                            userQuestion,
                            faq.getQuestion()
                    );

            if (score > highestScore) {
                highestScore = score;
                bestMatch = faq;
            }
        }

        // Minimum confidence threshold
        if (highestScore >= 0.60) {
            return bestMatch;
        }

        return null;
    }

    /**
     * Normalize text before comparison
     */
    private String normalize(String text) {

        return text.toLowerCase()
                .replaceAll("[^a-z0-9 ]", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    /**
     * Return all FAQs
     */
    public List<FAQ> getAllFaqs() {
        return knowledgeBaseService.getAllFaqs();
    }
}