package domain;


public class Luminaria extends Device{

    public Luminaria(String localizacao) {
        super(localizacao);
    }

    @Override
    public String getNome() {
        return "Luminaria";
    }
}
