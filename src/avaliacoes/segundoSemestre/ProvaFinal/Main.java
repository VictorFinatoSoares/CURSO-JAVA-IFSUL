package avaliacoes.segundoSemestre.ProvaFinal;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String arquivo = "src/avaliacoes/segundoSemestre/ProvaFinal/corridas.txt";

        try {
            BufferedReader buffer = new BufferedReader(new FileReader(arquivo));
            String linha = buffer.readLine();

            int totalTreinos = Integer.parseInt(linha);

            System.out.print("Pesquise por um corredor: ");
            String corredorPesquisado = sc.nextLine();

            double distanciaCorredorPesquisado = 0;
            int caloriasCorredorPesquisado = 0;
            boolean encontrouCorredorPesquisado = false;

            linha = buffer.readLine();

            double distanciaTotal = 0;

            double maiorDistancia = Double.parseDouble(linha.split("#")[2]);
            String corredorMaiorDistancia = linha.split("#")[1];
            String dataMaiorDistancia = linha.split("#")[0];

            int menorTempo = Integer.parseInt(linha.split("#")[3]);
            String corredorMenorTempo = linha.split("#")[1];
            String dataMenorTempo = linha.split("#")[0];

            double distanciaDeAna = 0;
            String treinosMais500Calorias = "";

            while (linha != null) {
                String[] linhaSeparada = linha.split("#");

                // Soma a distância da linha atual
                distanciaTotal += Double.parseDouble(linhaSeparada[2]);

                // Verifica se a distância da linha atual é maior
                if (Double.parseDouble(linhaSeparada[2]) > maiorDistancia) {
                    maiorDistancia = Double.parseDouble(linhaSeparada[2]);
                    corredorMaiorDistancia = linhaSeparada[1];
                    dataMaiorDistancia = linhaSeparada[0];
                }

                // Verifica se o tempo da linha atual é menor
                if (Double.parseDouble(linhaSeparada[3]) < menorTempo) {
                    menorTempo = Integer.parseInt(linhaSeparada[3]);
                    corredorMenorTempo = linhaSeparada[1];
                    dataMenorTempo = linhaSeparada[0];
                }

                // Verifica se o corredor da linha atual é a Ana
                if (linhaSeparada[1].equalsIgnoreCase("Ana")) {
                    distanciaDeAna += Double.parseDouble(linhaSeparada[2]); // Adiciona a distância de Ana na linha atual ao total percorrido por ela
                }

                // Se a quantidade de calorias gastas for maior ou igual à 500
                if (Integer.parseInt(linhaSeparada[4]) >= 500) {
                    // Concatena a String para que ela seja separada por # depois para imprimir. Ao separar, cada elemento é a mensagem com suas informações sobre o treino (formato abaixo)
                    // - DATA NOME (CALORIAS calorias)#
                    treinosMais500Calorias += "- " + linhaSeparada[0] + " " + linhaSeparada[1] + " " + "(" + linhaSeparada[4] + " calorias" + ")" + "#";
                }

                // Se encontrou o corredor pesquisado
                if (linhaSeparada[1].equalsIgnoreCase(corredorPesquisado)) {
                    distanciaCorredorPesquisado += Double.parseDouble(linhaSeparada[2]); // Adiciona a distância percorrida
                    caloriasCorredorPesquisado += Integer.parseInt(linhaSeparada[4]); // Adiciona as calorias gastas
                    encontrouCorredorPesquisado = true; // Marca como encontrado
                }

                linha = buffer.readLine();
            }

            System.out.println("\n=-=-=-=-= INFORMAÇÕES ADQUIRIDAS =-=-=-=-=\n");

            System.out.printf("Total de treinos: %d\n", totalTreinos);
            System.out.printf("Distância total: %.1f km\n", distanciaTotal);
            System.out.printf("Maior distância: %s - %.1f km (%s)\n", corredorMaiorDistancia, maiorDistancia, dataMaiorDistancia);
            System.out.printf("Menor tempo: %s - %d minutos (%s)\n", corredorMenorTempo, menorTempo, dataMenorTempo);
            System.out.printf("Distância média: %.2f km\n", distanciaTotal / totalTreinos);
            System.out.printf("Km corridos pela Ana: %.1f km\n", distanciaDeAna);
            System.out.println("\n--> Treinos com mais de 500 calorias:\n");
            String[] treinos500CaloriasSeparados =  treinosMais500Calorias.split("#");

            // Se há treinos que gastaram mais de 500 calorias
            if (treinos500CaloriasSeparados.length > 0) {
                // Exibe as informações de cada treino
                for (int i = 0; i < treinos500CaloriasSeparados.length; i++) {
                    System.out.println(treinos500CaloriasSeparados[i]);
                }
            } else {
                System.out.println("Não há treinos com mais de 500 calorias gastas.");
            }

            System.out.println("\n--> Informações do corredor pesquisado:");

            if (encontrouCorredorPesquisado) {
                System.out.printf("Nome: %s\n", corredorPesquisado.toUpperCase());
                System.out.printf("Distância percorrida: %.1f km\n", distanciaCorredorPesquisado);
                System.out.printf("Calorias gastas: %d calorias\n",  caloriasCorredorPesquisado);
            } else {
                System.out.printf("Não há registro de nenhum corredor chamado %s!\n", corredorPesquisado.toUpperCase());
            }

            buffer.close();
        } catch (FileNotFoundException e) {
            System.out.printf("%s não existe!\n", arquivo);
        } catch (IOException e) {
            System.out.printf("Erro de leitura em %s.\n", arquivo);
        }
    }
}
