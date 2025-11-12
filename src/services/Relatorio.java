package services;

import domain.Estufa;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Relatorio implements Serializable {
    private final LocalDate dataGeracao;
    private final Estufa estufa;
    private final Double mediaTemperatura;
    private final Double mediaUmidade;
    private final Double mediaLuminosidade;
    private final List<String> alertasGerados;

    public Relatorio(Estufa estufa, Double mediaTemperatura, Double mediaUmidade,
                     Double mediaLuminosidade, List<String> alertasGerados) {
        this.dataGeracao = LocalDate.now();
        this.estufa = estufa;
        this.mediaTemperatura = mediaTemperatura;
        this.mediaUmidade = mediaUmidade;
        this.mediaLuminosidade = mediaLuminosidade;
        this.alertasGerados = alertasGerados;
    }

    public String gerarResumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Date: ").append(dataGeracao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))).append("\n");
        sb.append("Greenhouse: ").append(estufa.getLoc()).append(" (ID: ").append(estufa.getId()).append(")\n");
        sb.append("\nAVERAGES:\n");
        sb.append(String.format("  Temperature: %.2f C\n", mediaTemperatura));
        sb.append(String.format("  Humidity: %.2f%%\n", mediaUmidade));
        sb.append(String.format("  Luminosity: %.2f lux\n", mediaLuminosidade));

        if (!alertasGerados.isEmpty()) {
            sb.append("\nALERTS:\n");
            alertasGerados.forEach(alerta -> sb.append("  ").append(alerta).append("\n"));
        } else {
            sb.append("\nNo alerts\n");
        }

        return sb.toString();
    }

    public void salvarSerializado(String nomeArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(this);
            System.out.println("Serialized report saved in: " + nomeArquivo);
        }
    }

    public static Relatorio carregarSerializado(String nomeArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            return (Relatorio) ois.readObject();
        }
    }
}