package com.spring.ai.demo.demo.entity;

public class FormatResponse {
    private String title;
    private String content;
    private String createdAt;
    private String keyPoints;

    public FormatResponse(String title, String content, String createdAt, String keyPoints) {
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.keyPoints = keyPoints;
    }

    public FormatResponse() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getKeyPoints() {
        return keyPoints;
    }

    public void setKeyPoints(String keyPoints) {
        this.keyPoints = keyPoints;
    }
}
