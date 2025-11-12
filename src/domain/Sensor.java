package domain;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class Sensor implements Serializable {
    private static final AtomicInteger staticId = new AtomicInteger(1);
    protected Integer id;
    protected String type;
    protected String unit;
    protected Double anualReading;
    protected Double maxLim;
    protected Double minLim;
    protected Queue<Double> leituras;

    public Sensor(String type, String unit, Double maxLim, Double minLim) {
        this.id = staticId.incrementAndGet();
        this.type = type;
        this.unit = unit;
        this.anualReading = 0.0;
        this.maxLim = maxLim;
        this.minLim = minLim;
        this.leituras = new LinkedList<>();

    }


    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", unit='" + unit + '\'' +
                ", anualReading=" + anualReading +
                ", maxLim=" + maxLim +
                ", minLim=" + minLim +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sensor sensor = (Sensor) o;
        return Objects.equals(id, sensor.id) && Objects.equals(type, sensor.type) && Objects.equals(unit, sensor.unit) && Objects.equals(anualReading, sensor.anualReading) && Objects.equals(maxLim, sensor.maxLim) && Objects.equals(minLim, sensor.minLim);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, unit, anualReading, maxLim, minLim);
    }

    public abstract void readData();

    public boolean verifyAlert() {
        return anualReading < minLim || anualReading > maxLim;
    }


    protected void adicionarAoHistorico(Double leitura) {
        leituras.add(leitura);
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getAnualReading() {
        return anualReading;
    }

    public void setAnualReading(Double anualReading) {
        this.anualReading = anualReading;
    }

    public Double getMaxLim() {
        return maxLim;
    }

    public void setMaxLim(Double maxLim) {
        this.maxLim = maxLim;
    }

    public Double getMinLim() {
        return minLim;
    }

    public void setMinLim(Double minLim) {
        this.minLim = minLim;
    }

    public Queue<Double> getLeituras() {
        return leituras;
    }

}
