package com.crud.demo;

public class BookDTO {

    private Long id;
    private String nome;
    private String categoria;

    public BookModel transformaParaObjeto() {
        BookModel model = new BookModel(nome, categoria);
        model.setId(id); // caso queira preservar id em operações (ex: update)
        return model;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
