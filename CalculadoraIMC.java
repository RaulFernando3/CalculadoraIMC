import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Bem-Vindo a calculadora de Índice de Massa Corporal (IMC)");


        System.out.println("Primeiro Digite seu Peso (em quilos)");
        Double Peso = sc.nextDouble();


        System.out.println("Agora digite sua Altura (em metros)");
        Double Altura = sc.nextDouble();


        Double IMC = Peso / (Altura * Altura);

        System.out.println("Seu Índice de Massa Corporal (IMC) é: " + String.format("%.2f", IMC));
        
        if (IMC<18.50) {
            System.out.println("Você está abaixo do peso!");

        } else if (IMC>=18.50 && IMC<25.00) {
            System.out.println("Seu peso está normal!");

        } else if (IMC>=25.00 && IMC<30.00) {
            System.out.println("Você está acima do peso, preste atenção!");

        } else if (IMC>30.00) {
            System.out.println("Você está obeso, cuidado!");
        }    
    }
}
