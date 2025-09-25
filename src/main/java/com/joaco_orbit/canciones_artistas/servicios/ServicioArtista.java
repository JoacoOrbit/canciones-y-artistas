package com.joaco_orbit.canciones_artistas.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joaco_orbit.canciones_artistas.repositorios.RepositorioArtista;
import java.util.List;
import com.joaco_orbit.canciones_artistas.modelos.Artista;

@Service
public class ServicioArtista {
    @Autowired
    private final RepositorioArtista repositorioArtista;

    public ServicioArtista (RepositorioArtista repositorioArtista){
        this.repositorioArtista = repositorioArtista;
    }

    public List<Artista> obtenerTodosLosArtistas(){
        return this.repositorioArtista.findAll();
    }

    public Artista obtenerArtistaPorId(Long id){
        return this.repositorioArtista.findById(id).orElse(null);
    }

    public void agregarArtista(Artista artista){
        this.repositorioArtista.save(artista);
    }
}
