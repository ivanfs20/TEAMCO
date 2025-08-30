package com.codi.core.services;

import com.codi.core.daos.PostulacionDao;
import com.codi.core.models.Postulacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PostulacioneService {

    @Autowired
    private PostulacionDao postulacionDao;

    /*
        INSERTAR
        ELIMIAR{
            Id
            Id Vacante -> Id usuario
        }
        ACTUALIZAR{
           Id - Id Usuario (email del usuario)
        }
        BUSCAR{
           Id
           All
           Date
           Id User
        }
     */

    public void save(Postulacion postulacion, Long id_user, Long id_vacante){
        //USUARIO (ID) - VACANTE (ID) | NO ESTE YA REGISTRADA LA POSTULACION
        Postulacion p = postulacionDao.findByIdUserAndIdVacante(id_user, id_vacante);
        if(p!=null){
            //throw new ("");
        }
        postulacionDao.save(postulacion);
    }

    public void deleteById(Long id){
        Postulacion p = postulacionDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");}
        }
        postulacionDao.deleteById(id);
    }

    public void deleteByIdUserAndIdVacante(Long id_user, Long id_vacante){
        Postulacion p = postulacionDao.findByIdUserAndIdVacante(id_user, id_vacante);
        if(p==null){
            //throw new ("");
        }
        postulacionDao.deleteByIdUserAndIdVacante(id_user, id_vacante);
    }

    public void updateById(Long id, boolean estado){
        Postulacion p = postulacionDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        postulacionDao.updateById(id, estado);
    }

    public Postulacion findById(Long id){
        Postulacion p = postulacionDao.findById(id).orElse(null);
        if(p==null){
            //throw new ();
        }
        return p;
    }

    public List<Postulacion> findAll(){
        List<Postulacion> p = postulacionDao.findAll();
        if(p==null){
            //throw new "");
        }
        return p;
    }

    public List<Postulacion> findByDate(LocalDate date){
        List<Postulacion> p = postulacionDao.findByDate(date);
        if(p==null){
            //throw new ("");
        }
        return p;
    }

    public List<Postulacion> findByIdUser(Long id){
        List<Postulacion> p = postulacionDao.findByIdUser(id);
        if(p==null){
            //throw new ("");
        }
        return p;
    }

}
