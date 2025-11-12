package services;

import domain.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class SistemaGestaoEstufas {
    private Map<Integer, Estufa> estufas;

    public SistemaGestaoEstufas() {
        this.estufas = new HashMap<>();
    }

    public void cadastrarEstufa(Estufa estufa) {
        if (estufas.containsKey(estufa.getId())) {
            throw new IllegalArgumentException("Greenhouse with ID " + estufa.getId() + " already exists!");
        }
        estufas.put(estufa.getId(), estufa);
        System.out.println("Greenhouse successfully registered!");
    }

    public Estufa consultarEstufa(Integer id) {
        Estufa estufa = estufas.get(id);
        if (estufa == null) {
            throw new IllegalArgumentException("Greenhouse with ID " + id + " not found!");
        }
        return estufa;
    }

    public void listarEstufas() {
        System.out.println("\n========== REGISTERED GREENHOUSES ==========");
        if (estufas.isEmpty()) {
            System.out.println("No greenhouses registered.");
            return;
        }
        estufas.values().forEach(e -> {
            System.out.println(e);
            System.out.println("Crops: " + e.getCulturas());
            System.out.println("----------------------------------------");
        });
    }

    public void monitorarTodasEstufas() {
        estufas.values().forEach(estufa -> {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("MONITORING - " + estufa.getLoc());
            System.out.println("=".repeat(50));

            estufa.readSensors();

            List<String> alertas = estufa.gerarAlertas();
            if (!alertas.isEmpty()) {
                System.out.println();
                alertas.forEach(System.out::println);
            }

            estufa.atuarDispositivos();

            System.out.println("\nENVIRONMENTAL AVERAGES:");
            System.out.printf("  Temperature: %.2f C\n", estufa.calcularMediaTemperatura());
            System.out.printf("  Humidity: %.2f%%\n", estufa.calcularMediaUmidade());
            System.out.printf("  Luminosity: %.2f lux\n", estufa.calcularMediaLuminosidade());
        });
    }

    public void gerarRelatorioGeral(String nomeArquivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("GREENGROW SYSTEM GENERAL REPORT\n");
        sb.append("=====================================\n\n");

        for (Estufa estufa : estufas.values()) {
            Relatorio rel = new Relatorio(
                    estufa,
                    estufa.calcularMediaTemperatura(),
                    estufa.calcularMediaUmidade(),
                    estufa.calcularMediaLuminosidade(),
                    estufa.gerarAlertas()
            );
            sb.append(rel.gerarResumo());
            sb.append("\n");
        }

        Files.writeString(Paths.get(nomeArquivo), sb.toString());
        System.out.println("General report saved in: " + nomeArquivo);
    }

    public void gerarRankingProdutividade() {
        System.out.println("\nGREENHOUSE PRODUCTIVITY RANKING");
        System.out.println("=".repeat(50));

        estufas.values().stream()
                .sorted((e1, e2) -> {
                    double prod1 = e1.getCulturas().stream()
                            .mapToDouble(c -> c.calcularProdutividadeEstimada(e1.getArea()))
                            .sum();
                    double prod2 = e2.getCulturas().stream()
                            .mapToDouble(c -> c.calcularProdutividadeEstimada(e2.getArea()))
                            .sum();
                    return Double.compare(prod2, prod1);
                })
                .forEach(estufa -> {
                    double prodTotal = estufa.getCulturas().stream()
                            .mapToDouble(c -> c.calcularProdutividadeEstimada(estufa.getArea()))
                            .sum();
                    System.out.printf("%s - %.2f kg estimated\n", estufa.getLoc(), prodTotal);
                });
    }

    public void salvarSistema(String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(estufas);
            System.out.println("System saved in: " + arquivo);
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarSistema(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            estufas = (Map<Integer, Estufa>) ois.readObject();
            System.out.println("System loaded from: " + arquivo);
        }
    }
}