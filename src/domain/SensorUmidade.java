package domain;

public class SensorUmidade extends Sensor{

    public SensorUmidade(Double maxLim, Double minLim) {
        super("Umidade", Unit.PERCENTAGE, maxLim, minLim);
    }

    @Override
    public void readData() {
        anualReading = minLim + Math.random() * (maxLim - minLim + 20) - 10;
        anualReading = Math.max(0, Math.min(100, anualReading));
        adicionarAoHistorico(anualReading);
    }
}
