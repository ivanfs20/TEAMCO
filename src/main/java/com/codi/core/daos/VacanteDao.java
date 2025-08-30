package com.codi.core.daos;

import com.codi.core.models.Usuario;
import com.codi.core.models.Vacante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface VacanteDao extends JpaRepository<Vacante, Long> {
    @Transactional
    @Modifying
    @Query(name = "Vacante.DeleteByIdProject")
    public void deleteByIdProject(@Param("id") Long id);

    @Transactional
    @Modifying
    @Query(name = "Vacante.UpdateById")
    public void updateById(@Param("rol") String rol,@Param("descripcion") String descripcion,@Param("nivel") String nivel, @Param("cantidad") int cantidad,@Param("estado") boolean estado,@Param("id") Long id);

    @Transactional
    @Modifying
    @Query(name = "Vacante.UpdateByIdProject")
    public void updateByIdProject(@Param("rol") String rol,@Param("descripcion") String descripcion,@Param("nivel") String nivel, @Param("cantidad") int cantidad,@Param("estado") boolean estado,@Param("id") Long id);

    @Query(name = "Vacante.FindByIdProject")
    public List<Vacante> findByIdProject(@Param("id") Long id);

    @Query(name = "Vacante.FindByIdUsuario")
    public List<Vacante> findByIdUsuario(@Param("id") Long id);

    @Query(name = "Vacante.FindByIdUsuarioRol")
    public Vacante findByIdUsuarioRol(@Param("id") Long id,@Param("rol") String rol);

}
