package org.example;

import Account.contaAccount;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        while (!valido) {


            try {
                System.out.println("===============================");
                System.out.println("Insira os dados da conta");
                System.out.print("Número");
                Integer nun = (int) sc.nextDouble();
                System.out.print("Titular");
                String nome = sc.next();
                System.out.print("Saldo inicial");
                double saldo = sc.nextDouble();
                System.out.print("Limite de saque");
                double limite = sc.nextDouble();
                // =================================
                contaAccount conta1 = new contaAccount(nun, nome, saldo, limite);

                System.out.println("deseja fazer saque? (S/N)");
                String es = sc.next();
                if (es.equalsIgnoreCase("S")) {
                    String novo;
                    do {
                        System.out.print("Digite o valor do saque");
                        double saque = sc.nextDouble();
                        conta1.saque(saque);
                        System.out.println("Novo saldo $" + conta1.getBalance());
                        System.out.println("Deseja fazer um novo saque? (S/N");
                        novo = sc.next();
                    } while (novo.equalsIgnoreCase("S"));

                } else {
                    System.out.println("ok");
                }
                valido = true;

            } catch (InputMismatchException e) {
                System.out.println("Erro de entrada: Você precisa digitar um valor numérico valido");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
