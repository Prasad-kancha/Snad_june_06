package com.spring.demo;

import com.spring.demo.dao.LibraryDAO;
import com.spring.demo.entity.Author;
import com.spring.demo.entity.Book;

//import dao.LibraryDAO;
//import entity.Author;
//import entity.Book;

public class MainApp {

    public static void main(String[] args) {

        LibraryDAO dao = new LibraryDAO();

        Author author = new Author(
                1,
                "Ramesh Kumar",
                "ramesh@gmail.com",
                5
        );

        Book book = new Book(
                101,
                "Java Programming",
                "Programming",
                550
        );

        dao.addAuthorWithBook(author, book);

        dao.viewAuthor(1);

        dao.deleteBook(101);
    }
}