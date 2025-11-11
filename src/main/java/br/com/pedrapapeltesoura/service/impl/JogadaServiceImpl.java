package br.com.pedrapapeltesoura.service.impl;

import br.com.pedrapapeltesoura.dto.JogadaRequest;
import br.com.pedrapapeltesoura.dto.JogadaResponse;
import br.com.pedrapapeltesoura.enums.Gesto;
import br.com.pedrapapeltesoura.service.JogadaService;
import org.springframework.stereotype.Service;

@Service
public class JogadaServiceImpl implements JogadaService {

    @Override
    public JogadaResponse jogada(JogadaRequest jogadaRequest) {
        JogadaResponse jogadaResponse = new JogadaResponse();

        Gesto jogadaComputador = Gesto.jogadaComputador();

        jogadaResponse.setComputerMove(jogadaComputador.name());
        jogadaResponse.setPlayerMove(jogadaRequest.getGesto().name());

        Gesto jogadaPlayer = jogadaRequest.getGesto();

        if (jogadaPlayer == jogadaComputador) {
            jogadaResponse.setResult("EMPATE");
        } else if (jogadaRequest.getGesto().jogada(jogadaComputador)) {
            jogadaResponse.setResult("GANHOU");
        } else {
            jogadaResponse.setResult("PERDEU");
        }

        return jogadaResponse;
    }
}
