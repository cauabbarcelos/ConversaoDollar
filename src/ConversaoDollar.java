import aplication.CurrrencyConverter;

import java.util.Currency;
import java.util.Scanner;

public class ConversaoDollar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual o preco do dollar?"  );
        double real = sc.nextDouble();
        System.out.print("Quantos dollar vc quer comprar? ");
        double dollar = sc.nextDouble();
        double resultado = CurrrencyConverter.DollarToReal(real , dollar);
        System.out.print("A conversao ficou o seguinte (dollar to real): "  + resultado);

        sc.close();


    }
}

