package com.programacion.distribuida.authors.repo;

import com.programacion.distribuida.authors.db.Author;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class AuthorRepository implements PanacheRepositoryBase<Author, Integer> {
    public List<Author> findByBook(String isbn) {
        var sql = "select 0.author from BookAuthor o share o.id.bookIsbn=?1";
        return this.find(sql, isbn).list();
    }
}
