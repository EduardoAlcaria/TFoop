package domain;

import java.io.Serializable;

public class Ventilador implements Controlavel, Serializable {
    private boolean ligado;
    private String localizacao;

    public Ventilador(String localizacao) {
        this.localizacao = localizacao;
        this.ligado = false;
    }

    @Override
    public void ligar() {
        if (!ligado){
            ligado = true;
        }
    }

    @Override
    public void desligar() {
        if (ligado){
            ligado = false;
        }

    }

    @Override
    public boolean verificarStatus() {
        return ligado;
    }

    @Override
    public String getNome() {
        return "Ventilador";
    }
}
