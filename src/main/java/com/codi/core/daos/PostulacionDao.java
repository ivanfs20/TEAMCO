package com.codi.core.daos;

import com.codi.core.models.Postulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostulacionDao extends JpaRepository<Postulacion, Long> {

    @Query(name = "Postulacion.FindByIdUserAndIdVacante")
    public Postulacion findByIdUserAndIdVacante(@Param("id_usuario") Long id_usuario, @Param("id_vacante") Long id_vacante);

    @Transactional
    @Modifying
    @Query(name = "Postulacion.DeleteByIdUserAndIdVacante")
    public void deleteByIdUserAndIdVacante(@Param("id_usuario") Long id_usuario, @Param("id_vacante") Long id_vacante);

    @Transactional
    @Modifying
    @Query(name = "Postulacion.UpdateById")
    public void updateById(@Param("id") Long id, @Param("estado") boolean estado);

    @Query(name = "Postulacion.FindByDate")
    public List<Postulacion> findByDate(@Param("date")LocalDate date);

    @Query(name = "Postulacion.FindByIdUser")
    public List<Postulacion> findByIdUser(@Param("id") Long id);
}
