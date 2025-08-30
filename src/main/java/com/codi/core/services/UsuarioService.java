package com.codi.core.services;

import com.codi.core.daos.UsuarioDao;
import com.codi.core.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioDao usuarioDao;
    /*
    INSERTAR
    ELIMINAR{
        Id
        Email
    }
    ACTUALIZAR {
        Id
        Email
    }
    BUSCAR{
        Id
        Name and last name
        All
        Date
    }
     */

    public void save(Usuario usuario){
        if(usuarioDao.findByEmailAndPassword(usuario.getCorreo(), usuario.getPassword())!=null){
            //throw new ("");
        }
        usuarioDao.save(usuario);
    }

    public void deleteById(Long id){
        if(usuarioDao.findById(id).orElse(null)!=null){
            usuarioDao.deleteById(id);
        }
        //throw new ("");
    }

    public void deleteByCorreo(String correo, String password){
        if(usuarioDao.findByEmailAndPassword(correo,password)!=null){
            usuarioDao.deleteByCorreo(correo);
        }

        //throw new ("");
    }

    //EN EL CONTROLLER DEBO DE CONVERTIR LA IMAGEN A BYTES
    //EL REQUEST PARAM DE LA FOTO ES UN MULTIPARTFILE Y CON EL METODO
    //.GETBYTES() OBTENGO LOS BYTES

    public void updateById(Usuario usuario){
        usuarioDao.updateById(usuario.getNombre(), usuario.getApellido()
        , usuario.getPassword(), usuario.getCorreo()
        , usuario.getBiografia(), usuario.getTecnologias(),usuario.getFoto(),usuario.getId());
    }

    public void updateByEmail(Usuario usuario){
        usuarioDao.updateByEmail(usuario.getNombre(), usuario.getApellido()
                , usuario.getPassword(),usuario.getBiografia(),
                usuario.getTecnologias(),usuario.getFoto(),
                usuario.getCorreo());
    }

    public Usuario findById(Long id){
        Usuario u = usuarioDao.findById(id).orElse(null);
        if(u==null){
            //throw new ("");
        }
        return u;
    }


    public Usuario findByNameAndLastName(String nombre, String apellido){
        Usuario u = usuarioDao.findByNameAndLastName(nombre, apellido);
        if(u==null){
            //throw new ("");
        }
        return u;
    }

    public List<Usuario> findAll(){
        List<Usuario> u = usuarioDao.findAll();
        if(u==null){
            //throw new ("");
        }
        return u;
    }

    public List<Usuario> findByDate(LocalDate date){
        List<Usuario> u = usuarioDao.findByDate(date);
        if(u==null){
            //throw new ("");
        }
        return u;
    }

    public boolean findByEmailAndPassword(String correo, String password){
        if(usuarioDao.findByEmailAndPassword(correo, password)!=null){
            return true;
        }
        return false;
    }

}
