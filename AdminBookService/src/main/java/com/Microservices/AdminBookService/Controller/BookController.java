package com.Microservices.AdminBookService.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Microservices.AdminBookService.Model.BookModel;
import com.Microservices.AdminBookService.Repo.BookRepo;
import com.Microservices.AdminBookService.Service.BookService;

@RestController
@RequestMapping("/admin")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepo bookRepo;
    
    @PostMapping("/addBook")
    public ResponseEntity<BookModel> addBook(
        @RequestParam(value="title", required=false) String title,
        @RequestParam(value="author",required=false) String author,
        @RequestParam(value="summary",required=false) String summary,
        @RequestParam(value="price",required=false) Long price
    ){
        BookModel book = new BookModel(
            null,
            title,
            author,
            summary,
            price
        );

        bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @DeleteMapping("/deleteBook/{id}")
    public String deleteBook(
        @PathVariable Long id
    ){
        bookService.deleteBook(id);
        return "Book Deleted Successfully";
    }


    @GetMapping("/books")
    public List<BookModel> getAllBooks() {
        return bookRepo.findAll();
    }

    @SuppressWarnings("null")
    @GetMapping("book/{id}")
    public BookModel getBookById(@PathVariable Long id) {
        return bookRepo.findById(id).orElse(null);
    }
}
