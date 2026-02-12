package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Library {

    private int bookId = 101;
    private String bookName = "Spring Framework";
    private boolean available = true;

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void issueBook() {
        if (available) {
            available = false;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Not Available");
        }
    }

    public void returnBook() {
        available = true;
        System.out.println("Book Returned Successfully");
    }
}
