package br.com.pedrapapeltesoura.service;

import br.com.pedrapapeltesoura.dto.JogadaRequest;
import br.com.pedrapapeltesoura.dto.JogadaResponse;

public interface JogadaService {

    JogadaResponse jogada(JogadaRequest jogadaRequest);
}
