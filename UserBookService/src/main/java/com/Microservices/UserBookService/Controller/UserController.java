package com.Microservices.UserBookService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Microservices.UserBookService.DTO.BookDTO;
import com.Microservices.UserBookService.FeignClient.AdminFeignClient;

@RestController
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private AdminFeignClient feignClient;

    @GetMapping("/getAllBooks")
    public List<BookDTO> getBooks(){
        return feignClient.getAllBooks();
    }

    @GetMapping("/getBook/{id}")
    public BookDTO getBook(@PathVariable Long id){
        return feignClient.getBookById(id);
    }
}
