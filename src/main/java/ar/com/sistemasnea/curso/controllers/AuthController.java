package ar.com.sistemasnea.curso.controllers;

import ar.com.sistemasnea.curso.dao.UsuarioDao;
import ar.com.sistemasnea.curso.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioDao usuarioDao;

    @RequestMapping(value = "login", method = RequestMethod.POST)
    public String login(@RequestBody Usuario usuario){
        if (usuarioDao.verificarEmailPassword(usuario)) {
          return "Ok";
        } else  {
           return "FALSE";
        }
    }
}
