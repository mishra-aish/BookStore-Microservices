package com.Microservices.UserBookService.FeignClient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Microservices.UserBookService.DTO.BookDTO;

@FeignClient(name="adminbookservice")
public interface AdminFeignClient {
    
    @GetMapping("/admin/books")
    List<BookDTO> getAllBooks();

    @GetMapping("/admin/book/{id}")
    BookDTO getBookById(@PathVariable Long id);
}
