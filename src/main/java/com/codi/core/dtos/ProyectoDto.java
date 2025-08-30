package com.codi.core.dtos;

import java.time.LocalDate;
import java.util.List;

public record ProyectoDto(Long id, String titulo, String descripcion, String categoria, boolean estado, List<String> tecnologias) {
}
