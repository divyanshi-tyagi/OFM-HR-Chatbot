package com.ofm.hrassistant.service;

import com.ofm.hrassistant.model.ChatResponse;
import com.ofm.hrassistant.model.FAQ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ChatService {

    @Autowired
    private FaqService faqService;

    /**
     * Process user message and return chatbot response.
     */
    public ChatResponse processMessage(String userMessage) {

        FAQ matchedFaq = faqService.findBestMatch(userMessage);

        ChatResponse response = new ChatResponse();

        // Generate timestamp
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        response.setTimestamp(timestamp);

        if (matchedFaq != null) {

            response.setResponse(matchedFaq.getAnswer());
            response.setCategory(matchedFaq.getCategory());

        } else {

            response.setResponse(
                    "I could not find an exact answer.\n\n" +
                    "Please contact the HR Department for further assistance."
            );

            response.setCategory("General");
        }

        return response;
    }
}