package br.com.pedrapapeltesoura.controller;

import br.com.pedrapapeltesoura.dto.JogadaRequest;
import br.com.pedrapapeltesoura.dto.JogadaResponse;
import br.com.pedrapapeltesoura.service.JogadaService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/play")
public class JogadaController {

    private final JogadaService jogadaService;

    public JogadaController(JogadaService jogadaService) {
        this.jogadaService = jogadaService;
    }

    @PostMapping
    public ResponseEntity<JogadaResponse> jogada(@Validated @RequestBody JogadaRequest request) {
        return ResponseEntity.ok(jogadaService.jogada(request));
    }
}
