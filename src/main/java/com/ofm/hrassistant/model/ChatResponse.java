package com.ofm.hrassistant.model;

public class ChatResponse {

    private String response;
    private String category;
    private String timestamp;

    // Default Constructor
    public ChatResponse() {
    }

    // Parameterized Constructor
    public ChatResponse(String response, String category, String timestamp) {
        this.response = response;
        this.category = category;
        this.timestamp = timestamp;
    }

    // Getter and Setter for response
    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    // Getter and Setter for category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Getter and Setter for timestamp
    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "ChatResponse{" +
                "response='" + response + '\'' +
                ", category='" + category + '\'' +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }
}