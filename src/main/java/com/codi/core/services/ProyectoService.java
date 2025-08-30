package com.codi.core.services;

import com.codi.core.daos.ProyectoDao;
import com.codi.core.models.Proyecto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoDao proyectoDao;

    /*
        INSERTAR //ID user -- Titulo
        ELIMIAR{
            Id
            Titulo (Id_user)
        }
        ACTUALIZAR{
            Id
        }
        BUSCAR{
            Id
            All
            Id_user
            Id_user and title
        }
     */

    public void save(Proyecto proyecto, Long id_user){
        Proyecto p = proyectoDao.findByTitleAndIdUser(id_user, proyecto.getTitulo());
        if(p!=null){
            //throw new ("");
        }
        proyectoDao.save(proyecto);
    }

    public void deleteById(Long id){
        Proyecto p = proyectoDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        proyectoDao.deleteById(id);
    }

    public void updateById(Proyecto proyecto){
        Proyecto p = proyectoDao.findById(proyecto.getId()).orElse(null);
        if(p==null){
            //throw new ("");
        }
        proyectoDao.updateById(proyecto.getTitulo(), proyecto.getDescripcion(), proyecto.getCategoria(), proyecto.isEstado(), proyecto.getTecnologias(), proyecto.getId());
    }

    public Proyecto findById(Long id){
        Proyecto p = proyectoDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        return p;
    }

    public List<Proyecto> findAll(){
        List<Proyecto> p = proyectoDao.findAll();
        if(p==null){
            //throw new ("");
        }
        return p;
    }

    public Proyecto findByIdUser(Long id){
        Proyecto p = proyectoDao.findByIdUser(id);
        if(p==null){
            //throw new ("");
        }
        return p;
    }



}
