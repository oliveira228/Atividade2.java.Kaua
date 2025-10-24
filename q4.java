import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite quanto vc ganha por hora: ");
        Double valorHora = scanner.nextDouble();
        System.out.println("Digite o numero de horas trabalhadas no mes: ");
        Double horasTrabalhadas = scanner.nextDouble();
        
        Double salario = valorHora * horasTrabalhadas;

        Double descontoIR = salario * 0.11;
        Double descontoINSS = salario * 0.08;
        Double descontoSindicato = salario * 0.05;
        
        Double salarioLiquido = salario - (descontoIR + descontoINSS + descontoSindicato);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);
        
        scanner.close();
    }
}
