package com.codi.core.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NamedQueries({
        @NamedQuery(name = "Usuario.FindByCorreoAndPassword", query = "from Usuario u where u.correo=:correo and u.password=:password"),
        @NamedQuery(name = "Usuario.DeleteByCorreo", query = "delete from Usuario u where u.correo=:correo"),
        @NamedQuery(name = "Usuario.UpdateById", query = "update Usuario u set u.nombre=:nombre, u.apellido=:apellido, u.correo=:correo, u.password=:password, u.biografia=:biografia, u.tecnologias=:tecnologias, u.foto=:foto where u.id=:id"),
        @NamedQuery(name = "Usuario.UpdateByEmail", query = "update Usuario u set u.nombre=:nombre, u.apellido=:apellido, u.password=:password, u.biografia=:biografia, u.tecnologias=:tecnologias, u.foto=:foto where u.correo=:correo"),
        @NamedQuery(name = "Usuario.FindByNameAndLastName", query = "from Usuario u where u.nombre=:nombre and u.apellido=:apellido"),
        @NamedQuery(name = "Usuario.FindByDate", query = "from Usuario u where u.fecha_registro=:fecha_registro")
})

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(length = 25, nullable = false)
    private String nombre;
    @Column(length = 50, nullable = false)
    private String apellido;
    @Column(length = 100, nullable = false)
    private String correo;
    @Column(nullable = false)
    private String password;
    @Column(length = 250)
    private String biografia;
    private List<String> tecnologias = new ArrayList<>();
    private LocalDate fecha_registro;
    @Lob
    private byte[] foto;
    //RELACION CON PROYECTO
    @JsonManagedReference
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Proyecto> proyectos = new ArrayList<>();
    @JsonManagedReference
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Postulacion> postulaciones = new ArrayList<>();

}
