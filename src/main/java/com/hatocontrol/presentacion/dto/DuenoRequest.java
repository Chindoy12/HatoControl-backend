package com.hatocontrol.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DuenoRequest(
        @NotBlank(message = "Escribe el nombre del dueño.")
        @Size(max = 100, message = "El nombre del dueño puede tener hasta 100 caracteres.") String nombre) {
}
