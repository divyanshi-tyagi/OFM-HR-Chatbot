package com.ofm.hrassistant.controller;

import com.ofm.hrassistant.model.ChatRequest;
import com.ofm.hrassistant.model.ChatResponse;
import com.ofm.hrassistant.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatService chatService;

    /**
     * Chat Endpoint
     *
     * URL:
     * POST /api/chat
     *
     * Request:
     * {
     *   "message":"How many casual leaves do I get?"
     * }
     */
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @RequestBody ChatRequest request) {

        if (request == null ||
                request.getMessage() == null ||
                request.getMessage().trim().isEmpty()) {

            ChatResponse errorResponse = new ChatResponse();

            errorResponse.setResponse(
                    "Please enter a valid question."
            );

            errorResponse.setCategory("Validation");

            return ResponseEntity.badRequest()
                    .body(errorResponse);
        }

        ChatResponse response =
                chatService.processMessage(
                        request.getMessage()
                );

        return ResponseEntity.ok(response);
    }
}