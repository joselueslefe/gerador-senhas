package com.example.gerador_senhas;


import org.springframework.web.bind.annotation.*;
import java.security.SecureRandom;

@RestController
@RequestMapping("/senha")
@CrossOrigin(origins = "*")
public class SenhaController {

    private static final String LETRAS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMEROS = "0123456789";
    private static final String SIMBOLOS = "!@#$%&*?";

    @GetMapping("/gerar")
    public String gerarSenha(
            @RequestParam int tamanho,
            @RequestParam boolean letras,
            @RequestParam boolean numeros,
            @RequestParam boolean simbolos
    ) {
        String caracteres = "";

        if (letras)   caracteres += LETRAS;
        if (numeros)  caracteres += NUMEROS;
        if (simbolos) caracteres += SIMBOLOS;

        if (caracteres.isEmpty()) return "Selecione ao menos uma opção!";

        SecureRandom random = new SecureRandom();
        StringBuilder senha = new StringBuilder();

        for (int i = 0; i < tamanho; i++) {
            int index = random.nextInt(caracteres.length());
            senha.append(caracteres.charAt(index));
        }

        return senha.toString();
    }
}