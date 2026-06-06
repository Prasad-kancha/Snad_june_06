package com.spring.demo.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Book {

    @Id
    private int bookId;

    private String bookName;

    private String category;

    private double price;

    @ManyToMany(mappedBy = "books")

    private List<Author> authors;

    // Constructors

    public Book() {
    }

    public Book(int bookId, String bookName,
                String category, double price) {

        this.bookId = bookId;
        this.bookName = bookName;
        this.category = category;
        this.price = price;
    }

    // Getters

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}