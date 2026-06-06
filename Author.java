package com.spring.demo.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
public class Author {

    @Id
    private int authorId;

    private String authorName;

    private String email;

    private int experience;

    @ManyToMany(cascade = CascadeType.ALL)

    @JoinTable(
        name = "author_book",

        joinColumns = @JoinColumn(name = "author_id"),

        inverseJoinColumns = @JoinColumn(name = "book_id")
    )

    private List<Book> books = new ArrayList<>();

    // Constructors

    public Author() {
    }

    public Author(int authorId, String authorName,
                  String email, int experience) {

        this.authorId = authorId;
        this.authorName = authorName;
        this.email = email;
        this.experience = experience;
    }

    // Getters and Setters

    public List<Book> getBooks() {
        return books;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getEmail() {
        return email;
    }

    public int getExperience() {
        return experience;
    }
}