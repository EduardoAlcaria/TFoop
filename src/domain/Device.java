package domain;

import java.io.Serializable;

public abstract class Device implements Serializable, Controlavel {
    private boolean ligado;
    private String localizacao;

    public Device (String localizacao) {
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



}
