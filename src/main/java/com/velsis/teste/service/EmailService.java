package com.velsis.teste.service;

import com.velsis.teste.model.Usuario;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void enviarEmail(Usuario usuario) {
        System.out.println("E-mail enviado para: " + usuario.getEmail());
    }
}