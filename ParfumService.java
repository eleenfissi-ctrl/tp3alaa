package com.alaa.parfum.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;

public interface ParfumService {
    Parfum saveParfum(Parfum p);
    Parfum updateParfum(Parfum p);
    void deleteParfum(Parfum p);
    void deleteParfumById(Long id);
    Parfum getParfum(Long id);
    List<Parfum> getAllParfums();
    Page<Parfum> getAllParfumsParPage(int page, int size);
    List<Parfum> findByNomParfum(String nom);
    List<Parfum> findByNomParfumContains(String nom);
    @Query("SELECT p FROM Parfum p WHERE p.nomParfum = :nom AND p.prixParfum = :prix")
    List<Parfum> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);
    @Query("SELECT p FROM Parfum p WHERE p.genre = ?1")
    List<Parfum> findByGenre(Genre genre);
    List<Parfum> findByGenreIdGenre(Long id);
    List<Parfum> findByOrderByNomParfumAsc();
    @Query("SELECT p FROM Parfum p ORDER BY p.nomParfum ASC, p.prixParfum ASC")
    List<Parfum> trierParfumsNomsPrix();
    List<Genre> getAllGenres(); 
}