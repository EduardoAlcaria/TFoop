package main;

import services.Relatorio;


import domain.*;
import services.*;


public class Main {
    public static void main(String[] args) {
        try {
            SistemaGestaoEstufas sistema = new SistemaGestaoEstufas();

            Estufa estufa1 = new Estufa("North Sector - Tomatoes", 150.0, Status.ATIVA);
            estufa1.cadastrarSensor(new SensorTemperatura(28.0, 18.0));
            estufa1.cadastrarSensor(new SensorUmidade(80.0, 60.0));
            estufa1.cadastrarSensor(new SensorLuminosidade(8000.0, 5000.0));
            estufa1.cadastrarSensor(new SensorIrrigacao(20.0, 10.0));
            estufa1.cadastrarCultura(new Cultura("Cherry Tomato", FaseCultura.CRESCIMENTO, 15.0, 500.0));
            estufa1.cadastrarCultura(new Cultura("Italian Tomato", FaseCultura.FLORACAO, 18.0, 650.0));

            Estufa estufa2 = new Estufa("South Sector - Lettuce", 100.0, Status.ATIVA);
            estufa2.cadastrarSensor(new SensorTemperatura(22.0, 15.0));
            estufa2.cadastrarSensor(new SensorUmidade(85.0, 70.0));
            estufa2.cadastrarSensor(new SensorLuminosidade(6000.0, 3000.0));
            estufa2.cadastrarCultura(new Cultura("Curly Lettuce", FaseCultura.COLHEITA, 12.0, 300.0));

            sistema.cadastrarEstufa(estufa1);
            sistema.cadastrarEstufa(estufa2);

            sistema.listarEstufas();

            for (int i = 1; i <= 3; i++) {
                System.out.println("\n\n");
                System.out.println("--".repeat(50));
                System.out.println("MONITORING CYCLE #" + i);
                System.out.println("--".repeat(50));

                sistema.monitorarTodasEstufas();

                Thread.sleep(2000);
            }

            sistema.gerarRankingProdutividade();

            System.out.println(estufa1.gerarRelatorioProdutividade());
            System.out.println(estufa2.gerarRelatorioProdutividade());

            Relatorio rel1 = new Relatorio(estufa1,
                    estufa1.calcularMediaTemperatura(),
                    estufa1.calcularMediaUmidade(),
                    estufa1.calcularMediaLuminosidade(),
                    estufa1.gerarAlertas());

            rel1.salvarSerializado("relatorio_estufa1.ser");

            sistema.gerarRelatorioGeral("relatorio_geral.txt");

            sistema.salvarSistema("sistema_greengrow.dat");

            System.out.println("\nSystem executed successfully!");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}