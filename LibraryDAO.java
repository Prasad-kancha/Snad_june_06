package com.spring.demo.dao;

//import entity.Author;
//import entity.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;
//import util.HibernateUtil;

import com.spring.demo.entity.Author;
import com.spring.demo.entity.Book;
import com.spring.demo.util.HibernateUtil;

public class LibraryDAO {

    // Add Author and Book
    public void addAuthorWithBook(Author author, Book book) {

        // Validations

        if(author.getAuthorName().isEmpty()) {

            System.out.println("Author name cannot be empty");
            return;
        }

        if(!author.getEmail().contains("@")) {

            System.out.println("Invalid email");
            return;
        }

        if(author.getExperience() <= 1) {

            System.out.println("Experience should be greater than 1");
            return;
        }

        if(book.getPrice() <= 100) {

            System.out.println("Book price should be greater than 100");
            return;
        }

        if(book.getCategory() == null) {

            System.out.println("Category cannot be null");
            return;
        }

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        // Assign Book to Author
        author.getBooks().add(book);

        session.persist(author);

        tx.commit();

        session.close();

        System.out.println("Author and Book Added Successfully");
    }

    // View Author Details
    public void viewAuthor(int id) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Author author = session.get(Author.class, id);

        if(author != null) {

            System.out.println("Author Name : "
                    + author.getAuthorName());

            System.out.println("Email : "
                    + author.getEmail());

            System.out.println("Experience : "
                    + author.getExperience());

            System.out.println("Books:");

            for(Book b : author.getBooks()) {

                System.out.println(b.getCategory());
            }
        }

        session.close();
    }

    // Delete Book
    public void deleteBook(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class, id);

        if(book != null) {

            session.remove(book);

            System.out.println("Book Deleted Successfully");
        }

        tx.commit();

        session.close();
    }
}
