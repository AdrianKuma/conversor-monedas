package com.conversion;

import com.conversion.monedas.ApiConversion;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws IOException, InterruptedException {

        ApiConversion conversion = new ApiConversion();
        Scanner scanner = new Scanner(System.in);
        int amount ;
        int opcion = 0;
        while  (opcion != 7 ){
            System.out.println("********");
            System.out.println("1) Dolar => Peso Argentino");
            System.out.println("2) Peso Argentino => Dolar");
            System.out.println("3) Dolar => Real Brasileno");
            System.out.println("4) Real Brasileno = Dolar");
            System.out.println("5) Dolar => Peso Colombiano");
            System.out.println("6) Peso Colombiano => Dolar");
            System.out.println("7) Salir");
            System.out.println("Elige una opcion valida");
            System.out.println("********");

            opcion = scanner.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("USD", "ARS", amount);
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("ARS", "USD", amount);
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("USD", "BRL", amount);
                    break;
                case 4:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("BRL", "USD", amount);
                    break;
                case 5:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("USD","COP",amount);
                    break;
                case 6:
                    System.out.println("Ingrese la cantidad deseada a convertir");
                    amount = scanner.nextInt();
                    conversion.convert("COP" , "USD", amount);
                    break;
                case 7:
                    System.out.println("Cerrando programa.");
                    break;
                default:
                    System.out.println("Opcion no valida intente de nuevo");
            }


        }
        scanner.close();
    }
}
