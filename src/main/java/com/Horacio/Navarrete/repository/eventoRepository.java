package com.Horacio.Navarrete.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Horacio.Navarrete.model.Evento;
@Repository

public class eventoRepository {
    private List <Evento> eventos = new ArrayList<>();
    private Long idCounter = 1L;

    public List <Evento> ObtenerEventos(){
        return eventos;
    }
      
    public Evento buscarPorIDEvento(long id){
                return eventos.stream()
                    .filter(evento -> evento.getId() == id)
                    .findFirst()
                    .orElse(null);
    }

    public Evento actualizarEvento(long id, Evento nuevo){
        Evento evento = buscarPorIDEvento(id);
        if (evento !=null ){
            evento.setFecha(nuevo.getFecha());
            evento.setId(nuevo.getId());
        }
        return null;
        
    }
    
    public Evento eliminarEvento(long id){
        Evento evento = buscarPorIDEvento(id);
        if (evento != null){
            eventos.remove(evento);
            return evento;
        }
        return null;
    }

    public Evento guarEvento(Evento evento){
        evento.setId(idCounter++);
        eventos.add(evento);
        return evento;
    }
}
