package ar.com.sistemasnea.curso.controllers;

import ar.com.sistemasnea.curso.models.Usuario;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UsuarioController {

    @RequestMapping("/prueba")
    public List<String> pruebas(){
        return List.of("Prueba", "Manzana", "Banana");
    }

    @RequestMapping("/getUser/{id}")
    public Usuario getUsuario(@PathVariable Long id){
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping("/editUser/{id}")
    public Usuario editar(String id){
        Usuario usuario = new Usuario();
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping("/deleteUser/{id}")
    public Usuario eliminar(){
        Usuario usuario = new Usuario();
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");
        return usuario;
    }

    @RequestMapping("/getUsers")
    public List<Usuario> getUsers(){
        List<Usuario> usuarios = new ArrayList<>();
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setApellido("Gaba");
        usuario.setNombre("Vic");
        usuario.setEmail("vic@mail.com");
        usuario.setPassword("password");

        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setApellido("Gaba");
        usuario2.setNombre("Juli");
        usuario2.setEmail("juli@mail.com");
        usuario2.setPassword("password");

        Usuario usuario3 = new Usuario();
        usuario3.setId(3L);
        usuario3.setApellido("Gaba");
        usuario3.setNombre("Timotea");
        usuario3.setEmail("timo@mail.com");
        usuario3.setPassword("password");

        usuarios.add(usuario);
        usuarios.add(usuario2);
        usuarios.add(usuario3);

        return usuarios;
    }
}
