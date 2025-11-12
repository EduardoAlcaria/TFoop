package domain;

public enum FaseCultura {

    GERMINACAO("GERMINACAO"),
    CRESCIMENTO("CRESCIMENTO"),
    FLORACAO("FLORACAO"),
    COLHEITA("COLHEITA");


    private final String getStatus;

    FaseCultura(String getStatus) {
        this.getStatus = getStatus;
    }

    public String getGetStatus() {
        return getStatus;
    }
}
