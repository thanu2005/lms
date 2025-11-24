package com.librario.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BookRequest {
    private String title;
    private String author;
    private String publisher;
    private String isbn;
    private Integer totalCopies = 1;
    private String description;
}
