
package com.currency;

import com.currency.model.ExchangeResponse;
import com.currency.service.CurrencyService;
import com.currency.util.CurrencyConverter;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CurrencyService service = new CurrencyService();

        int option = 0;

        while (option != 7) {

            System.out.println("\n===== Sea bienvenido/a al Conversor de Moneda =====");
            System.out.println("1) USD -> ARS");
            System.out.println("2) ARS -> USD");
            System.out.println("3) USD -> BRL");
            System.out.println("4) BRL -> USD");
            System.out.println("5) USD -> COP");
            System.out.println("6) COP -> USD");
            System.out.println("7) Salir");
            System.out.print("Elija una opción válida: ");

            try {
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Ingresa un número válido del menú");
                scanner.nextLine();
                continue;
            }

            if (option == 7) {
                System.out.println("Programa finalizado.");
                break;
            }

            if (option < 1 || option > 6) {
                System.out.println("Ingresa una opción correcta del menú");
                continue;
            }

            System.out.print("Ingresa la cantidad a convertir: ");
            double amount;

            try {
                amount = scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Ingresa una cantidad válida");
                scanner.nextLine();
                continue;
            }

            String base = "";
            String target = "";

            switch (option) {

                case 1 -> {
                    base = "USD";
                    target = "ARS";
                }

                case 2 -> {
                    base = "ARS";
                    target = "USD";
                }

                case 3 -> {
                    base = "USD";
                    target = "BRL";
                }

                case 4 -> {
                    base = "BRL";
                    target = "USD";
                }

                case 5 -> {
                    base = "USD";
                    target = "COP";
                }

                case 6 -> {
                    base = "COP";
                    target = "USD";
                }

            }

            ExchangeResponse response = service.getRates(base);

            double result = CurrencyConverter.convert(response, target, amount);

            System.out.println("\nResultado:");
            System.out.println(amount + " " + base + " = " + result + " " + target);

        }

        scanner.close();
    }
}
