package com.codi.core.dtos;

import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

public record UsuarioDto(Long id, String nombre, String apellido, String correo, String password, String biografia, List<String> tecnologias) {
}
