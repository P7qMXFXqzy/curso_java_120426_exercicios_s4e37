import java.util.Locale;
import java.util.Scanner;
import java.lang.Math;

public class Program {
	public static void main(String[] args) {
//------exercício 1--------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		int valor1, valor2;
		
		System.out.println("Digite o primeiro valor: ");
		valor1 = scanner.nextInt();
		System.out.println("Digite o segundo valor: ");
		valor2 = scanner.nextInt();
		System.out.printf("Soma = %d", (valor1 + valor2));
		
		scanner.close();
		
//------exercício 2--------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		Double valor1, valorArea;
		
		System.out.println("Digite o valor do raio do círculo: ");
		valor1 = scanner.nextDouble();
		valorArea = (3.14159 * (Math.pow(valor1, 2)));
		System.out.printf("\nValor da área do círculo: %.4f", valorArea);
		
		scanner.close();
		
//------exercício 3--------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		int valorA, valorB, valorC, valorD, diferenca;
		System.out.println("Digite quatro valores: ");
		valorA = scanner.nextInt();
		valorB = scanner.nextInt();
		valorC = scanner.nextInt();
		valorD = scanner.nextInt();
		diferenca = (valorA * valorB - valorC * valorD);
		System.out.println("DIFERENÇA = " + diferenca);
		
		scanner.close();
		
//------exercício 4--------------------------------------------------------------------------------------------
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		int numeroDoFuncionario, horasTrabalhadas;
		double recebidoPorHora, salario;
		
		System.out.print("Digite o número do funcionário: ");
		numeroDoFuncionario = scanner.nextInt();
		System.out.print("Horas trabalhadas: ");
		horasTrabalhadas = scanner.nextInt();
		System.out.println("Valor recebido por hora: ");
		recebidoPorHora = scanner.nextDouble();
		salario = recebidoPorHora * horasTrabalhadas;
		System.out.printf("\nFuncionário: %d\nSalário: U$%.2f", numeroDoFuncionario, salario);
		
		scanner.close();

//------exercício 5--------------------------------------------------------------------------------------------
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		int codigoPeca1, codigoPeca2, numeroDePecas1, numeroDePecas2;
		double valorUnitario1, valorUnitario2, precoPeca1, precoPeca2, total;
		
		System.out.println("Digite o código, quantidade, e valor unitário da peça 1: ");
		codigoPeca1 = scanner.nextInt();
		numeroDePecas1 = scanner.nextInt();
		valorUnitario1 = scanner.nextDouble();
		
		System.out.println("Digite o código, quantidade, e valor unitário da peça 2: ");
		codigoPeca2 = scanner.nextInt();
		numeroDePecas2 = scanner.nextInt();
		valorUnitario2 = scanner.nextDouble();
		
		total = (numeroDePecas1 * valorUnitario1 + numeroDePecas2 * valorUnitario2);
		System.out.printf("\nValor a pagar: R$%.2f", total);
		
		scanner.close();
		
		
//------exercício 6--------------------------------------------------------------------------------------------
		Locale.setDefault(Locale.US);
		Scanner scanner = new Scanner(System.in);
		double valorA, valorB, valorC, triangulo, circulo, trapezio, quadrado, retangulo;
		
		System.out.print("Digite os valores A, B e C: ");
		valorA = scanner.nextDouble();
		valorB = scanner.nextDouble();
		valorC = scanner.nextDouble();
		
		triangulo = valorA * valorC / 2;
		circulo = 3.14159 * (Math.pow(valorC, 2));
		trapezio = (valorA + valorB) * valorC / 2;
		quadrado = Math.pow(valorB, 2);
		retangulo = valorA * valorB;
		
		System.out.printf("\nTRIANGULO = %.3f\nCIRCULO = %.3f\nTRAPEZIO = %.3f\nQUADRADO = %.3f\nRETANGULO = %.3f\n", triangulo, circulo, trapezio, quadrado, retangulo);
		
		scanner.close();
	}
}
