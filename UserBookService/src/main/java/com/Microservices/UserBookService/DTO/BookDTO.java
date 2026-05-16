package com.Microservices.UserBookService.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class BookDTO {
    private Long id;
    private String title;
    private String author;
    private String summary;
    private Long price;
}
