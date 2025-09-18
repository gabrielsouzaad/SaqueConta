package application;

import entities.Conta;
import exception.RegraException;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe os dados da conta");
        System.out.print("Numero: ");
        int numero = sc.nextInt();
        System.out.print("Titular: ");
        sc.nextLine();
        String titular = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double conta = sc.nextDouble();
        System.out.print("Limite de saque: ");
        double limiteSaque = sc.nextDouble();

        Conta cc = new Conta(numero, titular, conta, limiteSaque);

        System.out.println();
        System.out.print("Informe a quantia desejada para sacar: ");
        double saque = sc.nextDouble();

        try {
            cc.saque(saque);
            System.out.println("Novo saldo: " + String.format("%.2f", cc.getSaldo()));
        }
        catch (RegraException e) {
            System.out.println(e.getMessage());
        }

        sc.close();

    }
}
