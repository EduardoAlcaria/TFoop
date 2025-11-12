package domain;

public enum Status {
    ATIVA("ATIVA"),
    EM_MANUTENCAO("MANUTENCAO"),
    DESATIVADA("DESATIVADA");

    private final String getStatus;

    Status(String getStatus) {
        this.getStatus = getStatus;
    }

    public String getGetStatus() {
        return getStatus;
    }
}
