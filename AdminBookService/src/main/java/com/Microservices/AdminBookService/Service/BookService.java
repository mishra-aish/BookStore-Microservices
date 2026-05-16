package com.Microservices.AdminBookService.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Microservices.AdminBookService.Model.BookModel;
import com.Microservices.AdminBookService.Repo.BookRepo;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    public void addBook(BookModel book) {
        if(book != null){
            bookRepo.save(book);
            System.out.println("Book Added Successfully");
        }else{
            System.out.println("Book Addition Failed");
        }
    }

    public void deleteBook(Long id) {
        if(id != null){
        bookRepo.deleteById(id);
        System.out.println("Deleted Book Successfully");
    }else{
        System.out.println("Failed to Deleted the Book");
    }
    
}
}