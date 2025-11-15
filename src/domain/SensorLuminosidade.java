package domain;

public class SensorLuminosidade extends Sensor{
    public SensorLuminosidade(Double maxLim, Double minLim) {
        super("Luminosidade", Unit.Lux, maxLim, minLim);
    }

    @Override
    public void readData() {
        anualReading = minLim + Math.random() * (maxLim - minLim + 1000) - 500;
        anualReading = Math.max(0, anualReading);
        adicionarAoHistorico(anualReading);
    }
}
