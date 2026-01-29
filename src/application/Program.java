package application;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<TaxPayer> payersList = new ArrayList<>();

        System.out.print("Digite o número de pagadores de impostos: ");
        int n = Integer.parseInt(sc.nextLine());

        for(int i = 1; i <= n; i++){
            System.out.println("Dados do " + i + "° pagador de Impostos:");
            System.out.print("Pessoa física ou jurídica (f/j)? ");
            char tipo = sc.nextLine().toLowerCase().charAt(0);

            if(tipo == 'f'){
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Renda anual: ");
                Double rendaAnual = Double.parseDouble(sc.nextLine());
                System.out.print("Gastos com saúde: ");
                Double gastosSaude = Double.parseDouble(sc.nextLine());
                payersList.add(new Individual(nome, rendaAnual, gastosSaude));

            } else if (tipo == 'j'){
                System.out.print("Nome: ");
                String nome =  sc.nextLine();
                System.out.print("Renda anual: ");
                Double rendaAnual = Double.parseDouble(sc.nextLine());
                System.out.print("Número de funcionários: ");
                Integer numeroFuncionarios = Integer.parseInt(sc.nextLine());
                payersList.add(new Company(nome, rendaAnual, numeroFuncionarios));

            }
        }

        System.out.println("\nIMPOSTOS PAGOS:");
        double sum = 0.0;
        for(TaxPayer tp : payersList) {
            System.out.println(tp);
            sum += tp.tax();
        }

        System.out.printf("\nTOTAL DE IMPOSTOS: $ %.2f%n", sum);
    }
}
