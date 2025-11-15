package domain;

public interface Controlavel {
    boolean verificarStatus();
    void ligar();
    void desligar();
    String getNome();
}