package domain;

import java.io.Serializable;

public class Ventilador extends Device{
    public Ventilador(String localizacao) {
        super(localizacao);
    }

    @Override
    public String getNome() {
        return "Ventilador";
    }


}
