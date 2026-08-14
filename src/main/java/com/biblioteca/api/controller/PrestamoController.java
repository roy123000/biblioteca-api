package com.biblioteca.api.controller;

import com.biblioteca.api.dto.PrestamoRequest;
import com.biblioteca.api.entity.Prestamo;
import com.biblioteca.api.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public ResponseEntity<List<Prestamo>> listarTodos() {
        return ResponseEntity.ok(prestamoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                prestamoService.buscarPorId(id)
        );
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Prestamo>> listarPorUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(
                prestamoService.listarPorUsuario(usuarioId)
        );
    }

    @PostMapping
    public ResponseEntity<Prestamo> registrarPrestamo(
            @Valid @RequestBody PrestamoRequest request) {

        Prestamo prestamo = prestamoService.registrarPrestamo(
                request.getUsuarioId(),
                request.getLibroId()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(prestamo);
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<Prestamo> devolverPrestamo(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                prestamoService.devolverPrestamo(id)
        );
    }
}