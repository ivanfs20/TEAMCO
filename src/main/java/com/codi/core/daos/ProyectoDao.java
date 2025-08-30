package com.codi.core.daos;

import com.codi.core.models.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProyectoDao extends JpaRepository<Proyecto, Long> {

    @Query(name = "Proyecto.FindByTitleAndIdUser")
    public Proyecto findByTitleAndIdUser(@Param("id_user") Long id_user, @Param("titulo") String titulo);

    @Modifying
    @Transactional
    @Query(name = "Proyecto.DeleteByTitleAndIdUser")
    public void deleteByTitleAndIdUser(@Param("titulo") String titulo, @Param("id") Long id);

    @Modifying
    @Transactional
    @Query(name = "Proyecto.UpdateById")
    public void updateById(@Param("titulo") String titulo, @Param("descripcion") String descripcion, @Param("categoria") String categoria, @Param("estado") boolean estado, @Param("tecnologias") List<String> tecnologias, @Param("id") Long id);

    @Query(name = "Proyecto.FindByIdUser")
    public Proyecto findByIdUser(@Param("id") Long id);

}
