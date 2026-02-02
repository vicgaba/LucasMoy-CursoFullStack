package ar.com.sistemasnea.curso.controllers;

import ar.com.sistemasnea.curso.dao.UsuarioDao;
import ar.com.sistemasnea.curso.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api")
public class UsuarioController implements UsuarioDao {

    @Autowired
    private UsuarioDao usuarioDao;

    @RequestMapping("/prueba")
    public List<String> pruebas(){
        return List.of("Prueba", "Manzana", "Banana");
    }

    @RequestMapping(value = "/getUser/{id}", method = RequestMethod.GET)
    public Usuario getUser(@PathVariable Long id){
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping("/editUser/{id}")
    public Usuario edit(Long id){
        Usuario usuario = new Usuario();
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping("/deleteUser/{id}")
    public Usuario delete(Long id){
        Usuario usuario = new Usuario();
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping(value = "/getUsers", method = RequestMethod.GET)
    public List<Usuario> getUsers(){
        return usuarioDao.getUsers();
    }
}
