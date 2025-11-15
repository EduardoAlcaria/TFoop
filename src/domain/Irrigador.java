package domain;



public class Irrigador extends Device {


    public Irrigador(String localizacao) {
        super(localizacao);
    }

    @Override
    public String getNome() {
        return "Irrigador";
    }
}
