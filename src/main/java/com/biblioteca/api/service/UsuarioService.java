package com.biblioteca.api.service;

import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario guardar(Usuario usuario) {

        if (usuario.getId() == null) {

            if (usuarioRepository.existsByUsername(usuario.getUsername())) {
                throw new RuntimeException("El username ya está registrado");
            }

            if (usuarioRepository.existsByEmail(usuario.getEmail())) {
                throw new RuntimeException("El email ya está registrado");
            }

        } else {

            Usuario usuarioExistente = buscarPorId(usuario.getId());

            if (!usuarioExistente.getUsername().equals(usuario.getUsername())
                    && usuarioRepository.existsByUsername(usuario.getUsername())) {
                throw new RuntimeException("El username ya está registrado");
            }

            if (!usuarioExistente.getEmail().equals(usuario.getEmail())
                    && usuarioRepository.existsByEmail(usuario.getEmail())) {
                throw new RuntimeException("El email ya está registrado");
            }
        }

        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        Usuario usuario = buscarPorId(id);
        usuarioRepository.delete(usuario);
    }
}