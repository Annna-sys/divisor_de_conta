import java.util.Locale;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas vão dividir?");
        int numeroPessoas = sc.nextInt();

        System.out.print("valor da conta?");
        double valorConta = sc.nextDouble();

        System.out.print("Qual o percentual de gorjeta?");
        double percentualGorjeta = sc.nextDouble();

        double gorjeta = valorConta * (percentualGorjeta / 100);
        double totalFinal = valorConta + gorjeta;

        double valorPorPessoa = totalFinal / numeroPessoas;
        System.out.printf("Total: %.2f%n", valorPorPessoa);

        sc.close();
    }
}
