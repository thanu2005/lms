package com.librario.controller;

import com.librario.model.Book;
import com.librario.dto.BookRequest;
import com.librario.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;
    public BookController(BookService s){ this.service = s; }

    @GetMapping
    public ResponseEntity<List<Book>> list(@RequestParam(required=false) String q){
        return ResponseEntity.ok(service.search(q));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody BookRequest req){
        Book b = new Book();
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        b.setPublisher(req.getPublisher());
        b.setIsbn(req.getIsbn());
        b.setTotalCopies(req.getTotalCopies()!=null?req.getTotalCopies():1);
        b.setAvailableCopies(b.getTotalCopies());
        b.setDescription(req.getDescription());
        return ResponseEntity.ok(service.save(b));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody BookRequest req){
        var opt = service.findById(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Book b = opt.get();
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        b.setPublisher(req.getPublisher());
        b.setIsbn(req.getIsbn());
        b.setTotalCopies(req.getTotalCopies()!=null?req.getTotalCopies():b.getTotalCopies());
        b.setAvailableCopies(Math.min(b.getAvailableCopies(), b.getTotalCopies()));
        b.setDescription(req.getDescription());
        return ResponseEntity.ok(service.save(b));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok("deleted");
    }
}
