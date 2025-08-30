package com.codi.core.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NamedQueries({
        @NamedQuery(name = "Postulacion.FindByIdUserAndIdVacante", query = "select p from Postulacion p where p.usuario.id =:id_usuario AND p.vacante.id =:id_vacante"),
        @NamedQuery(name = "Postulacion.DeleteByIdUserAndIdVacante", query = "delete from Postulacion p where p.usuario.id=:id_usuario and p.vacante.id=:id_vacante"),
        @NamedQuery(name = "Postulacion.UpdateById", query = "update Postulacion p set p.estado=:estado where p.id=:id"),
        @NamedQuery(name = "Postulacion.FindByDate", query = "from Postulacion p where p.fecha_aplicacion=:date"),
        @NamedQuery(name = "Postulacion.FindByIdUser", query = "from Postulacion p where p.usuario.id=:id")
})

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "postulaciones")
public class Postulacion {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false)
    private boolean estado;
    private LocalDate fecha_aplicacion;
    //RELACION CON USUARIO
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    //RELACION CON VACANTE
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "vacante_id")
    private Vacante vacante;
}
