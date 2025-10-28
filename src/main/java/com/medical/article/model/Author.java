package com.medical.article.model;

public class Author {
    private String name;
    private String title;
    private String affiliation;
    private String disclosure;

    public Author() {}

    public Author(String name, String title, String affiliation, String disclosure) {
        this.name = name;
        this.title = title;
        this.affiliation = affiliation;
        this.disclosure = disclosure;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAffiliation() {
        return affiliation;
    }

    public void setAffiliation(String affiliation) {
        this.affiliation = affiliation;
    }

    public String getDisclosure() {
        return disclosure;
    }

    public void setDisclosure(String disclosure) {
        this.disclosure = disclosure;
    }
}
