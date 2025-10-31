package com.crud.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private com.crud.demo.BookRepository bookRepository;

    public List<BookModel> findAll() {
        return bookRepository.findAll();
    }

    public Optional<BookModel> findById(Long id) {
        return bookRepository.findById(id);
    }

    public BookModel criarLivro(BookModel bookModel) {
        return bookRepository.save(bookModel);
    }

    public void deletarLivro(Long id) {
        Optional<BookModel> existing = bookRepository.findById(id);
        if (existing.isPresent()) {
            bookRepository.deleteById(id);
        } else {
            throw new RuntimeException("Livro com id " + id + " não encontrado.");
        }
    }

    public BookModel update(Long id, BookModel bookMode) {
        return bookRepository.findById(id).map(existing -> {
            existing.setCategoria(bookMode.getCategoria());
            existing.setNome(bookMode.getNome());
            return bookRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Livro com id " + id + " não encontrado."));
    }
}
