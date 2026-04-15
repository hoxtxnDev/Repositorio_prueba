package com.Horacio.Navarrete.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Horacio.Navarrete.model.Evento;
import com.Horacio.Navarrete.services.eventoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping ("/api/eventos")

public class eventoController {
    @Autowired
    private eventoService eventoService;

    @GetMapping
    public ResponseEntity<List<Evento>> ObtenerEventos(){
        return ResponseEntity.ok(eventoService.ObtenerEventos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Evento> buscarPorId(@PathVariable long id){
        Evento evento = eventoService.buscarPorIDEvento(id);
        if (evento != null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(evento);
    }
    
    @PostMapping
    public ResponseEntity<Evento> crearEvento(@RequestBody @Valid Evento evento){
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(eventoService.guarEvento(evento));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Evento> actualizarEvento(@PathVariable long id, @RequestBody @Valid Evento evento){
        Evento Actualizado = eventoService.actualizarEvento(id, evento);
        if (Actualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Evento> eliminarEvento(@PathVariable long id){
        Evento eliminado = eventoService.eliminarEvento(id);
        if (eliminado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(eliminado);
    }
    
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Evento>> buscarPorTipoEvento(@PathVariable String tipo){
        List<Evento> eventos = eventoService.buscarPorTipEventos(tipo);
        if (eventos.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(eventos);
    }
    
}
