package com.Horacio.Navarrete.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;

import com.Horacio.Navarrete.model.Evento;

import jakarta.validation.Valid;

@Service
public class eventoService {
    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> Listar(){
        return Service.Listar();
    }

    @Autowired
    @GetMapping ("/{id}")
    public String obtenerEventoPorId(long id){
        return "Obtener evento por ID";
    }

    @PostMapping
    public Evento crearEvento(@RequestBody @Valid Evento evento){
        return  Service.crearEvento(evento);
    }

    @PostMapping
    public String actualizarEvento(@PathVariable String id){
        return "Actualizar evento";
    }

    @GetMapping ("/{id}")
    public eventoService eliminarEvento(@PathVariable long id){
        return service.eliminarEvento(id);
    }



}
