package com.codi.core.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NamedQueries({
        @NamedQuery(name = "Proyecto.FindByTitleAndIdUser", query = "from Proyecto p where p.usuario.id=:id_user and p.titulo=:titulo"),
        @NamedQuery(name = "Proyecto.DeleteByTitleAndIdUser", query = "delete from Proyecto p where p.titulo=:titulo and p.usuario.id=:id"),
        @NamedQuery(name = "Proyecto.UpdateById", query = "update Proyecto p set p.titulo=:titulo, p.descripcion=:descripcion, p.categoria=:categoria, p.estado=:estado, p.tecnologias=:tecnologias where p.id=:id"),
        @NamedQuery(name = "Proyecto.FindByIdUser", query = "from Proyecto p where p.usuario.id=:id")
})

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "proyectos")
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(length = 25, nullable = false)
    private String titulo;
    @Column(length = 255, nullable = false)
    private String descripcion;
    @Column(nullable = false)
    private String categoria;
    @Column(nullable = false)
    private boolean estado;
    private LocalDate fecha_creacion;
    private List<String> tecnologias = new ArrayList<>();
    //RELACION CON USUARIO
    @JsonBackReference
    @ManyToOne
    private Usuario usuario;
    @Lob
    private byte[] banner;
    //RELACION CON VACANTE
    @JsonManagedReference
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "proyecto")
    private List<Vacante> vacantes = new ArrayList<>();

}
