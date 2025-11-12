package domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Estufa implements Serializable {
    private static final AtomicInteger staticID = new AtomicInteger(1);
    private Integer id;
    private String loc;
    private double area;
    private List<Cultura> culturas;
    private List<Sensor> sensors;
    private Status status;
    private final Ventilador ventilador;
    private final Irrigador irrigador;
    private final Luminaria luminaria;


    public Estufa(String loc, double area, Status status) {
        this.id = staticID.incrementAndGet();
        this.loc = loc;
        this.area = area;
        this.culturas = new ArrayList<>();
        this.sensors = new ArrayList<>();
        this.status = status;
        this.ventilador = new Ventilador(loc);
        this.irrigador = new Irrigador(loc);
        this.luminaria = new Luminaria(loc);
    }

    @Override
    public String toString() {
        return "Estufa{" +
                "id=" + id +
                ", loc='" + loc + '\'' +
                ", area=" + area +
                ", culturas=" + culturas +
                ", sensors=" + sensors +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Estufa estufa = (Estufa) o;
        return Double.compare(area, estufa.area) == 0 && Objects.equals(id, estufa.id) && Objects.equals(loc, estufa.loc) && Objects.equals(culturas, estufa.culturas) && Objects.equals(sensors, estufa.sensors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, loc, area, culturas, sensors);
    }


    public void cadastrarSensor(Sensor sensor){
        if (sensors.contains(sensor)){
            throw new IllegalArgumentException("a culture or a sensor already exists");
        }

        sensors.add(sensor);
    }

    public void cadastrarCultura (Cultura cultura){
        if (culturas.contains(cultura)){
            throw new IllegalArgumentException("a culture or a sensor already exists");
        }


        culturas.add(cultura);
    }



    public void removeCultura(Cultura cultura){
        if (!culturas.contains(cultura)){
            throw new IllegalArgumentException("there is no culture to remove");
        }
        culturas.remove(cultura);


    }

    public void readSensors(){
        sensors.forEach(Sensor::readData);
        sensors.forEach(System.out::println);

    }
    public List<String> gerarAlertas() {
        return sensors.stream()
                .filter(Sensor::verifyAlert)
                .map(s -> {
                    if (s.getAnualReading() < s.getMinLim()) {
                        return String.format("ALERT: %s low! %.2f %s (min: %.2f)",
                                s.getType(), s.getAnualReading(), s.getUnit(), s.getMinLim());
                    } else {
                        return String.format("ALERT: %s HIGH! %.2f %s (max: %.2f)",
                                s.getType(), s.getAnualReading(), s.getUnit(), s.getMaxLim());
                    }
                })
                .collect(Collectors.toList());
    }


    public void atuarDispositivos() {
        System.out.println("\n AUTOMATIC ACTUATION OF DEVICES");

        controlarTemperatura();
        controlarUmidade();
        controlarLuminosidade();
    }

    private void controlarTemperatura() {
        sensors.stream()
                .filter(s -> s instanceof SensorTemperatura)
                .findFirst()
                .ifPresent(sensor -> {
                    double temp = sensor.getAnualReading();
                    if (temp > sensor.getMaxLim()) {
                        ventilador.ligar();
                    } else if (temp < sensor.getMaxLim() - 2) {
                        ventilador.desligar();
                    }
                });
    }

    private void controlarUmidade() {
        sensors.stream()
                .filter(s -> s instanceof SensorUmidade)
                .findFirst()
                .ifPresent(sensor -> {
                    double humidade = sensor.getAnualReading();
                    if (humidade < sensor.getMinLim()) {
                        irrigador.ligar();
                    } else if (humidade > sensor.getMinLim() + 5) {
                        irrigador.desligar();
                    }
                });
    }

    private void controlarLuminosidade() {
        sensors.stream()
                .filter(s -> s instanceof SensorLuminosidade)
                .findFirst()
                .ifPresent(sensor -> {
                    double luz = sensor.getAnualReading();
                    if (luz < sensor.getMinLim()) {
                        luminaria.ligar();
                    } else if (luz > sensor.getMinLim() + 1000) {
                        luminaria.desligar();
                    }
                });
    }


    public double calcularMediaTemperatura() {
        return sensors.stream()
                .filter(s -> s instanceof SensorTemperatura)
                .mapToDouble(Sensor::getAnualReading)
                .average()
                .orElse(0.0);
    }

    public double calcularMediaUmidade() {
        return sensors.stream()
                .filter(s -> s instanceof SensorUmidade)
                .mapToDouble(Sensor::getAnualReading)
                .average()
                .orElse(0.0);
    }

    public double calcularMediaLuminosidade() {
        return sensors.stream()
                .filter(s -> s instanceof SensorLuminosidade)
                .mapToDouble(Sensor::getAnualReading)
                .average()
                .orElse(0.0);
    }


    public String gerarRelatorioProdutividade() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nPRODUCTIVITY REPORT\n");
        sb.append("Estufa: ").append(loc).append(" (").append(area).append(" m²)\n");
        sb.append("Culturas:\n");

        double produtividadeTotal = culturas.stream()
                .mapToDouble(c -> c.calcularProdutividadeEstimada(area))
                .sum();

        culturas.forEach(c -> {
            double prod = c.calcularProdutividadeEstimada(area);
            sb.append(String.format("  - %s: %.2f kg (phase: %s)\n",
                    c.getName(), prod, c.getFaseCultura()));
        });

        sb.append(String.format("TOTAL ESTIMATED PRODUCTION: %.2f kg\n", produtividadeTotal));
        return sb.toString();
    }




    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public List<Cultura> getCulturas() {
        return culturas;
    }

    public void setCulturas(List<Cultura> culturas) {
        this.culturas = culturas;
    }

    public List<Sensor> getSensors() {
        return sensors;
    }

    public void setSensors(List<Sensor> sensors) {
        this.sensors = sensors;
    }
}


