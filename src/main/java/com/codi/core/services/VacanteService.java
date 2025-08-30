package com.codi.core.services;

import com.codi.core.daos.ProyectoDao;
import com.codi.core.daos.VacanteDao;
import com.codi.core.models.Proyecto;
import com.codi.core.models.Vacante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacanteService {

    @Autowired
    private VacanteDao vacanteDao;
    @Autowired
    private ProyectoDao proyectoDao;

    /*
        INSERTAR
        ELIMINAR{
            Id
            Id Project
        }
        ACTUALIZAR{
            Id
            Id Project
        }
        BUSCAR{
            All
            Id
            Id Project
        }
     */

    //REVISAR DE NUEVO
    public void save(Vacante vacante, Long id_user, String rol){
        Vacante v = vacanteDao.findByIdUsuarioRol(id_user, rol);
        if (v!=null){
            //throw new ("");
        }
        vacanteDao.save(vacante);
    }

    public void deleteByIdProject(Long id){
        Proyecto p = proyectoDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        vacanteDao.deleteByIdProject(id);
    }

    public void deleteById(Long id){
        Vacante v = vacanteDao.findById(id).orElse(null);
        if(v==null){
            //throw new ("");
        }
        vacanteDao.deleteById(id);
    }

    public void updateById(String rol, String descripcion, String nivel, int cantidad, boolean estado, Long id){
        Vacante v = vacanteDao.findById(id).orElse(null);
        if(v==null){
            //throw new ("");
        }
        vacanteDao.updateById(rol, descripcion, nivel, cantidad, estado, id);
    }

    public void updateByIdProject(String rol, String descripcion, String nivel, int cantidad, boolean estado, Long id){
        Proyecto p = proyectoDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        vacanteDao.updateById(rol, descripcion, nivel, cantidad, estado, id);
    }

    public List<Vacante> findAll(){
        List<Vacante> v = vacanteDao.findAll();
        if(v==null){
            //throw new ("");
        }
        return v;
    }

    public List<Vacante> findAllByIdUsuario(Long id){
        List<Vacante> v = vacanteDao.findByIdUsuario(id);
        if(v==null){
            //throw new ("");
        }
        return v;
    }

    public Vacante findById(Long id){
        Vacante v = vacanteDao.findById(id).orElse(null);
        if(v==null){
            //throw new ("");
        }
        return v;
    }

    public List<Vacante> findByIdProject(Long id){
        Proyecto p = proyectoDao.findById(id).orElse(null);
        if(p==null){
            //throw new ("");
        }
        return vacanteDao.findByIdProject(id);
    }


}
