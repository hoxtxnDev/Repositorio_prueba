package com.Horacio.Navarrete.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Horacio.Navarrete.model.Evento;
@Repository

public class eventoRepository {
    private List <Evento> eventos = new ArrayList<>();
    Evento ev1 = new Evento(1L, "Concierto de Rock", "Música", "2023-10-15", 500, "Estadio Nacional");
    Evento ev2 = new Evento(2L, "Feria de Tecnología", "Tecnología", "2023-11-20", 300, "Centro de Convenciones");
    Evento ev3 = new Evento(3L, "Festival de Cine", "Cine", "2023-12-05", 200, "Cine Teatro");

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
            evento.setNombre(nuevo.getNombre());
            evento.setTipoEvento(nuevo.getTipoEvento());
            evento.setFecha(nuevo.getFecha());
            evento.setCantidad(nuevo.getCantidad());
            evento.setUbicacion(nuevo.getUbicacion());
            return evento;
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

    public List<Evento> buscarPorTipEventos(String tipoEvento){
        return eventos.stream()
            .filter(evento -> evento.getTipoEvento().equalsIgnoreCase(tipoEvento))
            .toList();
    }
}
