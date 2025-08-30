package com.codi.core.controllers;

import com.codi.core.dtos.ProyectoDto;
import com.codi.core.models.Proyecto;
import com.codi.core.models.Usuario;
import com.codi.core.services.ProyectoService;
import com.codi.core.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin("*")
@Controller
@RequestMapping("/")
public class Utils {
    @Autowired
    private ProyectoService proyectoService;
    @Autowired
    private UsuarioService usuarioService;


    Map<String, String> maps = new HashMap<>();

    List<String> names = List.of("1","2","3","4","5");

    public void count(){

        names.forEach(e->System.out.println(e));
    }


    @GetMapping("login")
    public String login(){
        return "login";
    }

    @PostMapping("home")
    public String home(@RequestParam(name = "correo") String correo, @RequestParam(name = "password") String password, Model model){

        if(correo.equals("") || password.equals("")){
            return "login";
        }

        if(usuarioService.findByEmailAndPassword(correo, password)){
            return "home";
        }

        return "login";
    }

    @GetMapping("home/all")
    public String home2(){
        return "home";
    }

    @GetMapping("/proyectos/all")
    public String proyectos(Model model){
        List<Proyecto> p = proyectoService.findAll();

        if(p==null){p=new ArrayList<>();}

        model.addAttribute("proyectos", p);
        return "proyectos";
    }

    @GetMapping("/register")
    public String register(){
        return "register";
    }

    @PostMapping("proyecto/save")
    public String save(@RequestBody ProyectoDto dto){
        //Proyecto p = Proyecto.builder()..build();
        return "proyectos";
    }

    @PostMapping("usuario/save")
    public String register(@RequestParam String nombre,@RequestParam String apellido,@RequestParam String correo,@RequestParam String password){
        Usuario u = Usuario.builder().nombre(nombre).apellido(apellido).correo(correo).password(password).build();
        usuarioService.save(u);
        return "login";
    }

}
