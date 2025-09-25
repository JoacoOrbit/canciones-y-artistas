package com.joaco_orbit.canciones_artistas.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.joaco_orbit.canciones_artistas.servicios.ServicioArtista;
import com.joaco_orbit.canciones_artistas.servicios.ServicioCanciones;

import jakarta.validation.Valid;

import com.joaco_orbit.canciones_artistas.modelos.Cancion;

@Controller
public class ControladorCanciones {
    @Autowired
    private final ServicioCanciones servicioCanciones;

    @Autowired
    private final ServicioArtista servicioArtista;

    public ControladorCanciones(ServicioCanciones servicioCanciones, ServicioArtista servicioArtista){
        this.servicioCanciones = servicioCanciones;
        this.servicioArtista = servicioArtista;
    }

    @GetMapping("/")
    public String incio(){
        return "redirect:/canciones";
    }
    @GetMapping("/canciones")
    public String desplegarCanciones(Model model){
        model.addAttribute("listaCanciones", servicioCanciones.obtenerTodasLasCanciones());
        return "canciones";
    }

    @GetMapping("/canciones/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable Long idCancion, Model model){
        model.addAttribute("cancion", servicioCanciones.obtenerCancionPorId(idCancion));
        return "detalleCancion";
    }

    @GetMapping("/canciones/formulario/agregar")
    public String formularioAgregarCancion(@ModelAttribute("nuevaCancion") Cancion nuevaCancion, Model modelo){
        modelo.addAttribute("artistas", servicioArtista.obtenerTodosLosArtistas());
        return "agregarCancion";
    }
    @PostMapping("/canciones/procesa/agregar")
    public String procesaAgregarCancion(@Valid @ModelAttribute("nuevaCancion") Cancion nuevaCancion, BindingResult validaciones, @RequestParam Long idArtista, Model modelo){
        if (validaciones.hasErrors()){ 
            modelo.addAttribute("artistas", servicioArtista.obtenerTodosLosArtistas());
            return "agregarCancion";
        } else {
            nuevaCancion.setArtista(servicioArtista.obtenerArtistaPorId(idArtista));
            this.servicioCanciones.agregarCancion(nuevaCancion);
            return "redirect:/canciones";
        }
    }

    @GetMapping("/canciones/formulario/editar/{idCancion}")
    public String formularioEditarCancion(@PathVariable Long idCancion, Model model){
        Cancion cancion = this.servicioCanciones.obtenerCancionPorId(idCancion);
        model.addAttribute("cancion", cancion);
        return "editarCancion";
    }

    @PutMapping("/canciones/procesa/editar/{idCancion}")
    public String procesaEditarCancion(@Valid @ModelAttribute("cancion") Cancion cancion, BindingResult validaciones, @PathVariable Long idCancion){
        if (validaciones.hasErrors()) {
            return "editarCancion";
        } else {
            cancion.setId(idCancion);
            servicioCanciones.agregarCancion(cancion);
            return "redirect:/canciones/detalle/" + idCancion;
        }
    }

    @DeleteMapping("/canciones/eliminar/{idCancion}")
    public String procesaEliminarCancion(@PathVariable Long idCancion){
        servicioCanciones.eliminaCancion(idCancion);
        return "redirect:/canciones";
    }
}
