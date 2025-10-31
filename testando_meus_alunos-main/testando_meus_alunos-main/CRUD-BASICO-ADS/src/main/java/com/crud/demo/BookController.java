package com.crud.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookModel>> listarLivros() {
        List<BookModel> list = bookService.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<?> criarLivro(@RequestBody BookModel bookModel) {
        try {
            BookModel savedBook = bookService.criarLivro(bookModel);
            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(savedBook.getId())
                    .toUri();
            return ResponseEntity.created(uri).body(savedBook);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao criar livro: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarLivro(@PathVariable Long id) {
        Optional<BookModel> book = bookService.findById(id);
        if (book.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        bookService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarLivro(@PathVariable Long id, @RequestBody BookModel bookModel) {
        Optional<BookModel> bookExistente = bookService.findById(id);
        if (bookExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            BookModel atualizado = bookService.update(id, bookModel);
            return ResponseEntity.ok(atualizado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao atualizar livro: " + e.getMessage());
        }
    }
}
