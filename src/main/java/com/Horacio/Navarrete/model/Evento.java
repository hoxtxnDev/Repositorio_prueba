package com.Horacio.Navarrete.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class eventoModel {
    @NotBlank
    private String nombre;

    @NotBlank
    private String tipoEvento;

    @NotBlank
    private String fecha;

    @NotEmpty
    private int cantidad;

    @NotBlank
    private String ubicacion; 
}
