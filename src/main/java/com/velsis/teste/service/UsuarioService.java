package com.velsis.teste.service;

import com.velsis.teste.model.Usuario;
import com.velsis.teste.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;

    public UsuarioService(UsuarioRepository usuarioRepository, EmailService emailService) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Usuario salvar(Usuario usuario) {
        // 1. Salva no banco de dados
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        // 2. Chama o e-mail passando o OBJETO usuarioSalvo inteiro:
        emailService.enviarEmail(usuarioSalvo);

        return usuarioSalvo;
    }

    public Page<Usuario> listar(String nome, Pageable pageable) {
        if (nome != null && !nome.isEmpty()) {
            return usuarioRepository.findByNomeContainingIgnoreCase(nome, pageable);
        }
        return usuarioRepository.findAll(pageable);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }
}