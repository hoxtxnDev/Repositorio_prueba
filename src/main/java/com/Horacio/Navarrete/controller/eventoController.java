package com.Horacio.Navarrete.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Horacio.Navarrete.model.Evento;
import com.Horacio.Navarrete.repository.eventoRepository;

@Service

public class eventoController {
    @Autowired
    private eventoRepository eventoRepository;

    public List <Evento> obtenerEvento(){
        return eventoRepository.obtenerEvento();
    }

    public Evento buscarPorIDEvento(long id){
        return eventoRepository.buscarPorIDEvento(id);
    }
    
    public Evento actualizarEvento(long id, Evento nuevo){
        return eventoRepository.actualizarEvento(id, nuevo);
    }

    public Evento eliminarEvento(long id){
        return eventoRepository.eliminarEvento(id);
    }

    public Evento guarEvento(Evento evento){
        return eventoRepository.guarEvento(evento);
    }
}
