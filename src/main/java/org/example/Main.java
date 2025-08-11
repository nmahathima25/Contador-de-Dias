package org.example;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Loop principal para permitir múltiplas entradas
        while (true) {
            System.out.println("-------------------------------------------------");
            System.out.println("Digite a data (formato DD/MM/AAAA) ou 'sair' para encerrar:");
            String dataInserida = scanner.nextLine();

            // Condição de saída do loop
            if (dataInserida.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataAlvo = LocalDate.parse(dataInserida, formatter);
                LocalDate dataAtual = LocalDate.now();

                // Garante que o Periodo seja sempre positivo
                LocalDate dataInicio = dataAtual;
                LocalDate dataFim = dataAlvo;
                if (dataAlvo.isBefore(dataAtual)) {
                    dataInicio = dataAlvo;
                    dataFim = dataAtual;
                }

                Period periodo = Period.between(dataInicio, dataFim);
                int anos = periodo.getYears();
                int meses = periodo.getMonths();
                int dias = periodo.getDays();

                String mensagem = "";

                if (dataAlvo.isAfter(dataAtual)) {
                    mensagem = "Faltam ";
                } else if (dataAlvo.isBefore(dataAtual)) {
                    mensagem = "Passaram ";
                } else {
                    System.out.println("A data inserida é hoje!");
                    continue; // Pula para a próxima iteração do loop
                }

                System.out.print(mensagem);
                if (anos > 0) {
                    System.out.print(anos + " ano(s) ");
                }
                if (meses > 0) {
                    System.out.print(meses + " mês(es) ");
                }
                if (dias > 0) {
                    System.out.print(dias + " dia(s) ");
                }

                System.out.println("para a data " + dataAlvo.format(formatter) + ".");

            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("Formato de data inválido. Use DD/MM/AAAA.");
            }
        }

        scanner.close();
    }
}