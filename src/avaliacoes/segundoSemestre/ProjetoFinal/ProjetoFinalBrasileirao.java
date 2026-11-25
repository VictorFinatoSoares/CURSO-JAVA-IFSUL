package avaliacoes.segundoSemestre.ProjetoFinal;

import java.util.Scanner;
import java.io.*;

public class ProjetoFinalBrasileirao {
    public static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        String arquivo = "src/avaliacoes/segundoSemestre/ProjetoFinal/classificacao_brasileirao.txt";
        String[][] times = new String[20][10];

        int quantidadeTimes = lerArquivo(arquivo, times);

        if (quantidadeTimes > 0) {
            executarMenu(times, quantidadeTimes);
        } else {
            System.out.println("ERRO: Não encontramos dados de nenhum time!");
        }
    }

    public static int lerArquivo(String arquivo, String[][] times) {
        int quantidadeTimes = 0;

        try {
            BufferedReader buffer = new BufferedReader(new FileReader(arquivo));
            String linha = buffer.readLine();
            linha = buffer.readLine();

            while (linha != null && quantidadeTimes < times.length) {
                times[quantidadeTimes] = linha.split(";");
                quantidadeTimes++;
                linha = buffer.readLine();
            }

            buffer.close();
        } catch (FileNotFoundException e) {
            System.out.printf("%s não existe!\n", arquivo);
        } catch (IOException e) {
            System.out.printf("Erro de leitura em %s.\n", arquivo);
        }

        return quantidadeTimes;
    }

    public static int somarColuna(String[][] times, int quantidadeTimes, int coluna) {
        int soma = 0;

        for (int i = 0; i < quantidadeTimes; i++) {
            soma += Integer.parseInt(times[i][coluna]);
        }

        return soma;
    }

    public static double calcularMedia(int total, int quantidadeTimes) {
        return (double) total / quantidadeTimes;
    }

    public static int encontrarMaior(String[][] times, int quantidadeTimes, int coluna) {
        int indiceMaior = 0;

        for (int i = 1; i < quantidadeTimes; i++) {
            if (Integer.parseInt(times[i][coluna]) > Integer.parseInt(times[indiceMaior][coluna])) {
                indiceMaior = i;
            }
        }

        return indiceMaior;
    }

    public static int encontrarMenor(String[][] times, int quantidadeTimes, int coluna) {
        int indiceMenor = 0;

        for (int i = 1; i < quantidadeTimes; i++) {
            if (Integer.parseInt(times[i][coluna]) < Integer.parseInt(times[indiceMenor][coluna])) {
                indiceMenor = i;
            }
        }

        return indiceMenor;
    }

    public static int contarSaldoPositivo(String[][] times, int quantidadeTimes) {
        int quantidade = 0;
        int colunaSaldoDeGols = 9;

        for (int i = 0; i < quantidadeTimes; i++) {
            if (Integer.parseInt(times[i][colunaSaldoDeGols]) > 0) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public static void exibirGraficoGols(String[][] times, int quantidadeTimes) {
        int colunaGols = 7;
        int colunaNomes = 1;

        for (int i = 0; i < quantidadeTimes; i++) {
            System.out.printf("[ %s ]: (", times[i][colunaNomes]);

            for (int j = 0; j < Integer.parseInt(times[i][colunaGols]); j++) {
                System.out.print("*");
            }

            System.out.println(")");
        }
    }

    public static void exibirRelatorio(String[][] times, int quantidadeTimes) {
        int colunaNome = 1;
        int colunaPontos = 2;
        int colunaVitorias = 4;
        int colunaGols = 7;

        int lider = encontrarMaior(times, quantidadeTimes, colunaPontos);
        int lanterna = encontrarMenor(times, quantidadeTimes, colunaPontos);
        int timeComMaisVitorias = encontrarMaior(times, quantidadeTimes, colunaVitorias);
        int totalPontos = somarColuna(times, quantidadeTimes, colunaPontos);
        int totalGols = somarColuna(times, quantidadeTimes, colunaGols);
        double mediaGols = calcularMedia(totalGols, quantidadeTimes);
        int timesComSaldoPositivo = contarSaldoPositivo(times, quantidadeTimes);

        System.out.println("\n=-=-=-=-=-= RELATÓRIO DO BRASILEIRÃO 2026 (34 JOGOS POR TIME) =-=-=-=-=-=-=\n");
        System.out.printf("Líder: %s (%s pontos)\n", times[lider][colunaNome], times[lider][colunaPontos]);
        System.out.printf("Lanterna: %s (%s pontos)\n", times[lanterna][colunaNome], times[lanterna][colunaPontos]);
        System.out.printf("Total de pontos somados: %d\n", totalPontos);
        System.out.printf("Média de gols marcados por time: %.2f\n", mediaGols);
        System.out.printf("Time com mais vitórias: %s (%s vitórias)\n", times[timeComMaisVitorias][colunaNome], times[timeComMaisVitorias][colunaVitorias]);
        System.out.printf("Quantidade de times com saldo de gols positivo: %d de %d\n", timesComSaldoPositivo, quantidadeTimes);

        System.out.println("\n=-=-=--=-=-=-=-= GRÁFICO DE GOLS POR TIME (CADA * É UM GOL MARCADO) =-=-=--=-=-=-=-=\n");
        exibirGraficoGols(times, quantidadeTimes);
    }

    public static void pesquisarTime(String[][] times, int quantidadeTimes) {
        int colunaNome = 1;
        System.out.print("Pesquise um time: ");
        String timePesquisado = sc.nextLine();
        boolean encontrou = false;

        for (int i = 0; i < quantidadeTimes; i++) {
            if (times[i][colunaNome].equalsIgnoreCase(timePesquisado)) {
                System.out.printf("Dados encontrados sobre o %s:\n", timePesquisado);
                for (String info : times[i]) {
                    System.out.print(info + " ");
                }
                System.out.println();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.printf("%s não foi encontrado na tabela!\n", timePesquisado);
        }
    }

    public static void executarMenu(String[][] times, int quantidadeTimes) {
        int opcao;

        do {
            System.out.println("\n===== MENU BRASILEIRÃO 2026 =====");
            System.out.println("1 - Relatório geral");
            System.out.println("2 - Gráfico de gols por time");
            System.out.println("3 - Total de gols marcados");
            System.out.println("4 - Média de gols por time");
            System.out.println("5 - Mostrar líder");
            System.out.println("6 - Mostrar lanterna");
            System.out.println("7 - Time com mais vitórias");
            System.out.println("8 - Quantidade de times com saldo positivo");
            System.out.println("9 - Pesquisar um time");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String entrada = sc.nextLine();
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    exibirRelatorio(times, quantidadeTimes);
                    break;
                case 2:
                    System.out.println("\nGRÁFICO DE GOLS (CADA * REPRESENTA UM GOL)");
                    exibirGraficoGols(times, quantidadeTimes);
                    break;
                case 3:
                    System.out.printf("Total de gols marcados: %d\n", somarColuna(times, quantidadeTimes, 7));
                    break;
                case 4:
                    int totalGols = somarColuna(times, quantidadeTimes, 7);
                    System.out.printf("Média de gols por time: %.2f\n", calcularMedia(totalGols, quantidadeTimes));
                    break;
                case 5:
                    int lider = encontrarMaior(times, quantidadeTimes, 2);
                    System.out.printf("Líder: %s (%s pontos)\n", times[lider][1], times[lider][2]);
                    break;
                case 6:
                    int lanterna = encontrarMenor(times, quantidadeTimes, 2);
                    System.out.printf("Lanterna: %s (%s pontos)\n", times[lanterna][1], times[lanterna][2]);
                    break;
                case 7:
                    int maisVitorias = encontrarMaior(times, quantidadeTimes, 4);
                    System.out.printf("Time com mais vitórias: %s (%s vitórias)\n", times[maisVitorias][1], times[maisVitorias][4]);
                    break;
                case 8:
                    System.out.printf("Times com saldo positivo: %d de %d\n", contarSaldoPositivo(times, quantidadeTimes), quantidadeTimes);
                    break;
                case 9:
                    pesquisarTime(times, quantidadeTimes);
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida. Digite um número do menu.");
            }
        } while (opcao != 0);
    }
}
