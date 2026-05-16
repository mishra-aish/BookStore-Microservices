package com.Microservices.AdminBookService.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Microservices.AdminBookService.Model.BookModel;

public interface BookRepo extends JpaRepository<BookModel, Long>{
    
}
