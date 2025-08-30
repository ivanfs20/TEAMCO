package com.codi.core.exceptions.controllersadevice.d;

import com.codi.core.exceptions.NotFound;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionsController {

    public String notFound(NotFound e, Model model){
        model.addAttribute("errorMessage",e.getMessage());
        return "error/409";
    }

}
