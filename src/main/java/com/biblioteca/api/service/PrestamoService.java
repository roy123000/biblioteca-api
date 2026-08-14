package com.biblioteca.api.service;

import com.biblioteca.api.entity.Libro;
import com.biblioteca.api.entity.Prestamo;
import com.biblioteca.api.entity.Usuario;
import com.biblioteca.api.repository.LibroRepository;
import com.biblioteca.api.repository.PrestamoRepository;
import com.biblioteca.api.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LibroRepository libroRepository;

    public PrestamoService(
            PrestamoRepository prestamoRepository,
            UsuarioRepository usuarioRepository,
            LibroRepository libroRepository) {

        this.prestamoRepository = prestamoRepository;
        this.usuarioRepository = usuarioRepository;
        this.libroRepository = libroRepository;
    }

    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }

    public Prestamo buscarPorId(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Préstamo no encontrado"));
    }

    public List<Prestamo> listarPorUsuario(Long usuarioId) {

        if (!usuarioRepository.existsById(usuarioId)) {
            throw new RuntimeException("Usuario no encontrado");
        }

        return prestamoRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public Prestamo registrarPrestamo(Long usuarioId, Long libroId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() ->
                        new RuntimeException("Usuario no encontrado"));

        Libro libro = libroRepository.findById(libroId)
                .orElseThrow(() ->
                        new RuntimeException("Libro no encontrado"));

        if (libro.getDisponibles() <= 0) {
            throw new RuntimeException(
                    "No hay ejemplares disponibles de este libro");
        }

        libro.setDisponibles(libro.getDisponibles() - 1);
        libroRepository.save(libro);

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucion(null);
        prestamo.setDevuelto(false);

        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public Prestamo devolverPrestamo(Long id) {

        Prestamo prestamo = buscarPorId(id);

        if (Boolean.TRUE.equals(prestamo.getDevuelto())) {
            throw new RuntimeException(
                    "El préstamo ya fue devuelto");
        }

        prestamo.setDevuelto(true);
        prestamo.setFechaDevolucion(LocalDate.now());

        Libro libro = prestamo.getLibro();
        libro.setDisponibles(libro.getDisponibles() + 1);

        libroRepository.save(libro);

        return prestamoRepository.save(prestamo);
    }
}