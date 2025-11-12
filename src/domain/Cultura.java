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
        double multiplicador = 0;
        if (faseCultura.equals(faseCultura.GERMINACAO)){
            multiplicador = 0.2;
        }

        if (faseCultura.equals(faseCultura.CRESCIMENTO)){
            multiplicador = 0.5;
        }

        if (faseCultura.equals(faseCultura.FLORACAO)){
            multiplicador = 0.8;
        }

        if (faseCultura.equals(faseCultura.COLHEITA)){
            multiplicador = 1.0;
        }


        return producaoEstimativa * multiplicador * areaEstufa / 100;
    }

    private void updateGrowth(FaseCultura faseCultura){
        this.faseCultura = faseCultura;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FaseCultura getFaseCultura() {
        return faseCultura;
    }

    public void setFaseCultura(FaseCultura faseCultura) {
        this.faseCultura = faseCultura;
    }

    public Double getNecessidadeHidrica() {
        return necessidadeHidrica;
    }

    public void setNecessidadeHidrica(Double necessidadeHidrica) {
        this.necessidadeHidrica = necessidadeHidrica;
    }

    public Double getProducaoEstimativa() {
        return producaoEstimativa;
    }

    public void setProducaoEstimativa(Double producaoEstimativa) {
        this.producaoEstimativa = producaoEstimativa;
    }
}
