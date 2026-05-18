package ar.com.sistemasnea.curso.controllers;

import ar.com.sistemasnea.curso.dao.UsuarioDao;
import ar.com.sistemasnea.curso.models.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @RequestMapping(value = "/deleteUser/{id}", method = RequestMethod.DELETE)
    public void delete(@PathVariable Long id){
        usuarioDao.delete(id);
    }

    @RequestMapping(value = "/addUser", method = RequestMethod.POST)
    public void add(@RequestBody Usuario usuario){
        usuarioDao.add(usuario);
    }

    @RequestMapping(value = "/getUsers", method = RequestMethod.GET)
    public List<Usuario> getUsers(){
        return usuarioDao.getUsers();
    }
}
