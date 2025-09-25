package com.joaco_orbit.canciones_artistas.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joaco_orbit.canciones_artistas.modelos.Cancion;
import com.joaco_orbit.canciones_artistas.repositorios.RepositorioCanciones;
import java.util.List;

@Service
public class ServicioCanciones {
    @Autowired
    private final RepositorioCanciones repositorioCanciones;

    public ServicioCanciones (RepositorioCanciones repositorioCanciones){
        this.repositorioCanciones = repositorioCanciones;
    }
    
    public List<Cancion> obtenerTodasLasCanciones(){
        return this.repositorioCanciones.findAll();
    }

     public Cancion obtenerCancionPorId(Long id){
        return this.repositorioCanciones.findById(id).orElse(null);  
    }

    public Cancion agregarCancion(Cancion nuevaCancion){
        return this.repositorioCanciones.save(nuevaCancion);
    }

    public Cancion editarCancion(Cancion cancion){
        return this.repositorioCanciones.save(cancion);
    }

    public void eliminaCancion(Long idCancion){
        this.repositorioCanciones.deleteById(idCancion);
    }
}
