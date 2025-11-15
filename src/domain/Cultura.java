package domain;

import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class Cultura implements Serializable {
    private static final AtomicInteger staticId = new AtomicInteger(1);
    protected Integer id;
    protected String name;
    protected FaseCultura faseCultura;
    protected Double necessidadeHidrica;
    protected Double producaoEstimativa;

    public Cultura(String name, FaseCultura faseCultura, Double necessidadeHidrica, Double producaoEstimativa) {
        this.id = staticId.incrementAndGet();
        this.name = name;
        this.faseCultura = faseCultura;
        this.necessidadeHidrica = necessidadeHidrica;
        this.producaoEstimativa = producaoEstimativa;
    }

    @Override
    public String toString() {
        return "Cultura{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", faseCultura=" + faseCultura +
                ", necessidadeHidrica=" + necessidadeHidrica +
                ", producaoEstimativa=" + producaoEstimativa +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cultura cultura = (Cultura) o;
        return Objects.equals(id, cultura.id) && Objects.equals(name, cultura.name) && faseCultura == cultura.faseCultura && Objects.equals(necessidadeHidrica, cultura.necessidadeHidrica) && Objects.equals(producaoEstimativa, cultura.producaoEstimativa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, faseCultura, necessidadeHidrica, producaoEstimativa);
    }


    public double calcularProdutividadeEstimada(double areaEstufa) {

        double multiplicador = switch (faseCultura){
            case COLHEITA -> 1.0;
            case GERMINACAO -> 0.2;
            case CRESCIMENTO -> 0.5;
            case FLORACAO -> 0.8;
        };

        return producaoEstimativa * multiplicador * areaEstufa / 100;
    }


    public String getName() {
        return name;
    }


    public FaseCultura getFaseCultura() {
        return faseCultura;
    }

}
