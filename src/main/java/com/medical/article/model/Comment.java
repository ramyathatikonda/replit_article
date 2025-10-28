package com.medical.article.model;

public class Comment {
    private String id;
    private String authorName;
    private String authorTitle;
    private String content;
    private String timestamp;

    public Comment() {}

    public Comment(String id, String authorName, String authorTitle, String content, String timestamp) {
        this.id = id;
        this.authorName = authorName;
        this.authorTitle = authorTitle;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorTitle() {
        return authorTitle;
    }

    public void setAuthorTitle(String authorTitle) {
        this.authorTitle = authorTitle;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
