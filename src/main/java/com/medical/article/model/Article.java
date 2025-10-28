package com.medical.article.model;

import java.util.List;

public class Article {
    private String id;
    private String title;
    private String category;
    private String publishDate;
    private List<Author> authors;
    private String summary;
    private String content;
    private int views;
    private int savedCount;

    public Article() {}

    public Article(String id, String title, String category, String publishDate, 
                   List<Author> authors, String summary, String content, int views, int savedCount) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.publishDate = publishDate;
        this.authors = authors;
        this.summary = summary;
        this.content = content;
        this.views = views;
        this.savedCount = savedCount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getSavedCount() {
        return savedCount;
    }

    public void setSavedCount(int savedCount) {
        this.savedCount = savedCount;
    }
}
