package com.ofm.hrassistant.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ofm.hrassistant.model.FAQ;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class JsonKnowledgeBaseService {

    private List<FAQ> faqList = new ArrayList<>();

    /**
     * Automatically loads FAQs when application starts.
     */
    @PostConstruct
    public void loadFaqs() {

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("data/faqs.json");

            if (inputStream == null) {
                System.out.println("ERROR: faqs.json not found!");
                return;
            }

            faqList = mapper.readValue(
                    inputStream,
                    new TypeReference<List<FAQ>>() {}
            );

            System.out.println("================================");
            System.out.println("FAQs Loaded Successfully");
            System.out.println("Total FAQs : " + faqList.size());
            System.out.println("================================");

        } catch (Exception e) {

            System.out.println("Failed to load FAQ data");
            e.printStackTrace();
        }
    }

    /**
     * Returns all FAQs.
     */
    public List<FAQ> getAllFaqs() {
        return faqList;
    }

    /**
     * Reload FAQs manually if needed.
     */
    public void reloadFaqs() {
        loadFaqs();
    }
}