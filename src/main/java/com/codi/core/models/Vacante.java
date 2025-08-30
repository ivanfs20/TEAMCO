package com.codi.core.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NamedQueries({
        @NamedQuery(name = "Vacante.DeleteByIdProject", query = "delete from Vacante v where v.proyecto.id=:id"),
        @NamedQuery(name = "Vacante.UpdateById", query = "update Vacante v set v.rol=:rol, v.descripcion=:descripcion, v.nivel=:nivel, v.cantidad=:cantidad, v.estado=:estado where v.id=:id"),
        @NamedQuery(name = "Vacante.UpdateByIdProject", query = "update Vacante v set v.rol=:rol, v.descripcion=:descripcion, v.nivel=:nivel, v.cantidad=:cantidad, v.estado=:estado where v.proyecto.id=:id"),
        @NamedQuery(name = "Vacante.FindByIdProject", query = "select v from Vacante v join v.proyecto p where p.id=:id"),
        @NamedQuery(name = "Vacante.FindByIdUsuario", query = "select v from Vacante v join v.proyecto p join p.usuario u where u.id=:id"),
        @NamedQuery(name = "Vacante.FindByIdUsuarioRol", query = "select v from Vacante v join v.proyecto p join p.usuario u where u.id=:id and v.rol=:rol")
})

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "vacantes")
public class Vacante {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private String rol;
    @Column(length = 250)
    private String descripcion;
    @Column(nullable = false)
    private String nivel;
    @Column(nullable = false)
    private int cantidad;
    @Column(nullable = false)
    private boolean estado;
    //RELACION CON PROYECTO
    @JsonBackReference
    @ManyToOne
    private Proyecto proyecto;
    //RELACION CON VACANTE
    @JsonManagedReference
    @OneToMany(mappedBy = "vacante", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Postulacion> postulaciones;
}
