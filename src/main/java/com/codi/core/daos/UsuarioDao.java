package com.codi.core.daos;

import com.codi.core.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UsuarioDao extends JpaRepository<Usuario, Long> {

    @Query(name = "Usuario.FindByCorreoAndPassword")
    public Usuario findByEmailAndPassword(@Param("correo") String correo, @Param("password") String password);

    @Transactional
    @Modifying
    @Query(name = "Usuario.DeleteByCorreo")
    public void deleteByCorreo(@Param("correo") String correo);

    @Transactional
    @Modifying
    @Query(name = "Usuario.UpdateById")
    public void updateById(@Param("nombre") String nombre, @Param("apellido") String apellido, @Param("password") String password, @Param("correo") String correo, @Param("biografia") String biografia, @Param("tecnologias") List<String> tecnologias, @Param("foto") byte[] foto, @Param("id") Long id);

    @Transactional
    @Modifying
    @Query(name = "Usuario.UpdateByEmail")
    public void updateByEmail(@Param("nombre") String nombre, @Param("apellido") String apellido, @Param("password") String password, @Param("biografia") String biografia, @Param("tecnologias") List<String> tecnologias, @Param("foto") byte[] foto, @Param("correo") String correo);

    @Query(name = "Usuario.FindByNameAndLastName")
    public Usuario findByNameAndLastName(@Param("nombre") String nombre, @Param("apellido") String apellido);

    @Query(name = "Usuario.FindByDate")
    public List<Usuario> findByDate(@Param("fecha_registro")LocalDate fecha_registro);
}
