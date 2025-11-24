package com.librario.service;

import com.librario.model.Book;
import com.librario.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;
    public BookService(BookRepository repo){ this.repo = repo; }
    public Book save(Book b){ return repo.save(b); }
    public List<Book> search(String q){
        if(q==null||q.isBlank()) return repo.findAll();
        return repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q,q);
    }
    public java.util.Optional<Book> findById(Long id){ return repo.findById(id); }
    public void delete(Long id){ repo.deleteById(id); }
}
