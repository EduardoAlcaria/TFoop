package domain;

public class SensorTemperatura extends Sensor {


    public SensorTemperatura(Double maxLim, Double minLim) {
        super("Temperatura", "°C", maxLim, minLim);
    }

    @Override
    public void readData() {
        anualReading = minLim + Math.random() * (maxLim - minLim + 10) - 5;
        adicionarAoHistorico(anualReading);
    }


}
