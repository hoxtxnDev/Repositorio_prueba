package com.Horacio.Navarrete.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Evento {
    private long id;
    
    @NotBlank (message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank (message = "El tipo de evento no puede estar vacío")
    private String tipoEvento;

    @NotBlank (message = "La fecha no puede estar vacía")
    private String fecha;

    @Positive (message = "La cantidad tiene que ser superior a 0") 
    private int cantidad;

    @NotBlank (message = "La ubicación no puede estar vacío")
    private String ubicacion; 

    
}
