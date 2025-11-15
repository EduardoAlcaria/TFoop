package domain;

public class SensorIrrigacao extends Sensor{

    public SensorIrrigacao(Double maxLim, Double minLim) {
        super("Irrigação", Unit.LITERS, maxLim, minLim);
    }

    @Override
    public void readData() {
        anualReading = minLim + Math.random() * (maxLim - minLim + 5) - 2.5;
        anualReading = Math.max(0, anualReading);
        adicionarAoHistorico(anualReading);
    }
}
