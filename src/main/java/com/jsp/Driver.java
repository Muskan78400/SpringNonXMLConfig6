package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Library;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Library library = context.getBean(Library.class);

        System.out.println("Book ID: " + library.getBookId());
        System.out.println("Book Name: " + library.getBookName());
        System.out.println("Available: " + library.isAvailable());

        library.issueBook();
        library.returnBook();

        context.close();
    }
}
