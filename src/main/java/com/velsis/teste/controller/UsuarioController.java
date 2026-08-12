package com.velsis.teste.controller;

import com.velsis.teste.model.Usuario;
import com.velsis.teste.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> cadastrar(@Valid @RequestBody Usuario usuario) {
        // Alinhado com o método do UsuarioService:
        Usuario salvo = usuarioService.salvar(usuario); 
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<Page<Usuario>> listar(
            @RequestParam(required = false) String nome,
            Pageable pageable) {
        Page<Usuario> usuarios = usuarioService.listar(nome, pageable);
        return ResponseEntity.ok(usuarios);
    }

    // Endpoint obrigatório no PDF: Consulta por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}