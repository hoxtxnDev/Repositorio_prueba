package com.Horacio.Navarrete.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Horacio.Navarrete.model.Evento;

@Service
public class eventoService {
    @Autowired
    private com.Horacio.Navarrete.repository.eventoRepository eventoRepository;

    public List<Evento> ObtenerEventos(){
        return eventoRepository.ObtenerEventos();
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

    public List<Evento> buscarPorTipEventos(String tipoEvento){
        return eventoRepository.buscarPorTipEventos(tipoEvento);
    }



}
