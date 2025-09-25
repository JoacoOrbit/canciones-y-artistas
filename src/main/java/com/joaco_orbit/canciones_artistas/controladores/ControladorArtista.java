package com.joaco_orbit.canciones_artistas.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.joaco_orbit.canciones_artistas.servicios.ServicioArtista;

import jakarta.validation.Valid;

import com.joaco_orbit.canciones_artistas.modelos.Artista;

@Controller
public class ControladorArtista {

    @Autowired
    private final ServicioArtista servicioArtista;

    public ControladorArtista(ServicioArtista servicioArtista){
        this.servicioArtista = servicioArtista;
    }
    
    @GetMapping("/artistas")
    public String desplegarArtistas(Model modelo){
        modelo.addAttribute("artistas", servicioArtista.obtenerTodosLosArtistas());
        return "artistas";
    }

    @GetMapping("/artistas/detalle/{idArtista}")
    public String formularioAgregarArtista(@PathVariable Long idArtista, Model modelo){
        modelo.addAttribute("artista", servicioArtista.obtenerArtistaPorId(idArtista));
        return "detalleArtista";
    }

    @GetMapping("/artistas/formulario/agregar")
    public String formularioAgregarArtista (@ModelAttribute("artista") Artista artista){
        return "agregarArtista";
    }

    @PostMapping("/artistas/procesa/agregar")
    public String procesaAgregarArtista(@Valid @ModelAttribute("artista") Artista artista, BindingResult validaciones){
        if (validaciones.hasErrors()){
            return "agregarArtista";
        } else {
            servicioArtista.agregarArtista(artista);
            return "redirect:/artistas";
        }
        
    }
}
