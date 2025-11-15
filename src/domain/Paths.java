package domain;


public enum Paths {
    RELATORIOSER("relatorio_estufa1.ser"),
    REALATORIOGERAL1("relatorio_geral.txt"),
    SISTAMADAT("sistema_greengrow.dat");

    public final String path;

    Paths(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
