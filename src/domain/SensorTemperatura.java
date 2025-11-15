package domain;

public class SensorTemperatura extends Sensor {


    public SensorTemperatura(Double maxLim, Double minLim) {
        super("Temperatura", Unit.DEGREES, maxLim, minLim);
    }

    @Override
    public void readData() {
        anualReading = minLim + Math.random() * (maxLim - minLim + 10) - 5;
        adicionarAoHistorico(anualReading);
    }


}
