package ar.com.sistemasnea.curso.dao;

import ar.com.sistemasnea.curso.models.Usuario;

import java.util.List;

public interface UsuarioDao {

    List<Usuario> getUsers();
    Usuario getUser(Long id);
    Usuario edit(Long id);
    void delete(Long id);
    void add(Usuario usuario);

    boolean verificarEmailPassword(Usuario usuario);
}
