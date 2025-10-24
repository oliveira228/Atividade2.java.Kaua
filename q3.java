import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Digite quanto vc ganha por hora: ");
        Double valorHora = scanner.nextDouble();
        System.out.println("Digite o numero de horas  trabalhasdas no mes: ");
        Double horasTrabalhadas = scanner.nextDouble();
        Double salario = valorHora * horasTrabalhadas;
        System.out.println("Seu salario mensal é de: " + salario);
    }
}
