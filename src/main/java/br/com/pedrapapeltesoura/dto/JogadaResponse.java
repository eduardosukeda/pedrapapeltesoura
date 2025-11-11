package br.com.pedrapapeltesoura.dto;

public class JogadaResponse {
    private String playerMove;
    private String computerMove;
    private String result;

    public JogadaResponse() {
    }

    public JogadaResponse(String playerMove, String computerMove, String result) {
        this.playerMove = playerMove;
        this.computerMove = computerMove;
        this.result = result;
    }

    public String getPlayerMove() {
        return playerMove;
    }

    public void setPlayerMove(String playerMove) {
        this.playerMove = playerMove;
    }

    public String getComputerMove() {
        return computerMove;
    }

    public void setComputerMove(String computerMove) {
        this.computerMove = computerMove;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
