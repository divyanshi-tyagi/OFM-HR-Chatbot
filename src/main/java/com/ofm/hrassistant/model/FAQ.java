package com.ofm.hrassistant.model;

import java.util.List;

public class FAQ {

    private String category;
    private String question;
    private String answer;
    private List<String> keywords;

    // Default Constructor
    public FAQ() {
    }

    // Parameterized Constructor
    public FAQ(String category, String question, String answer, List<String> keywords) {
        this.category = category;
        this.question = question;
        this.answer = answer;
        this.keywords = keywords;
    }

    // Getters and Setters

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    @Override
    public String toString() {
        return "FAQ{" +
                "category='" + category + '\'' +
                ", question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                ", keywords=" + keywords +
                '}';
    }
}