package com.ofm.hrassistant.controller;

import com.ofm.hrassistant.model.FAQ;
import com.ofm.hrassistant.service.FaqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/faqs")
public class FaqController {

    @Autowired
    private FaqService faqService;

    /**
     * Get all FAQs
     * URL:
     * GET /api/faqs
     */
    @GetMapping
    public List<FAQ> getAllFaqs() {
        return faqService.getAllFaqs();
    }

    /**
     * Search FAQs
     * URL:
     * GET /api/faqs/search?keyword=leave
     */
    @GetMapping("/search")
    public List<FAQ> searchFaqs(
            @RequestParam String keyword) {

        List<FAQ> allFaqs = faqService.getAllFaqs();
        List<FAQ> results = new ArrayList<>();

        String searchTerm = keyword.toLowerCase();

        for (FAQ faq : allFaqs) {

            boolean matchFound = false;

            // Search in Question
            if (faq.getQuestion() != null &&
                    faq.getQuestion()
                            .toLowerCase()
                            .contains(searchTerm)) {

                matchFound = true;
            }

            // Search in Answer
            if (!matchFound &&
                    faq.getAnswer() != null &&
                    faq.getAnswer()
                            .toLowerCase()
                            .contains(searchTerm)) {

                matchFound = true;
            }

            // Search in Category
            if (!matchFound &&
                    faq.getCategory() != null &&
                    faq.getCategory()
                            .toLowerCase()
                            .contains(searchTerm)) {

                matchFound = true;
            }

            // Search in Keywords
            if (!matchFound &&
                    faq.getKeywords() != null) {

                for (String key : faq.getKeywords()) {

                    if (key.toLowerCase()
                            .contains(searchTerm)) {

                        matchFound = true;
                        break;
                    }
                }
            }

            if (matchFound) {
                results.add(faq);
            }
        }

        return results;
    }
}