package com.joaco_orbit.canciones_artistas.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.joaco_orbit.canciones_artistas.modelos.Artista;

@Repository
public interface RepositorioArtista extends CrudRepository<Artista, Long> {
    List<Artista> findAll();
}
