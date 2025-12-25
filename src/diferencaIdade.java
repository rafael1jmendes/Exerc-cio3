import java.util.Scanner;

public class diferencaIdade
 { public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
   
    // Pessoa 1
    System.out.println("Digite o nome da primeira pessoa: ");
    String nome1 = scanner.nextLine();

    System.out.println("Digite a idade da primeira pessoa: ");
    int idade1 = scanner.nextInt();
    scanner.nextLine(); // Quebra a linha 


    // Pessoa 2
    System.out.println("Digite o nome da segunda pessoa: ");
    String nome2 = scanner.nextLine();

    System.out.println("Digite a idade da segunda pessoa: ");
    int idade2 = scanner.nextInt();



    // Cálculo da diferença de idade
    int diferenca = Math.abs(idade1 - idade2);


    System.out.println("Pessoa 1: " + nome1 + " ( " + idade1 + " anos )");
    System.out.println("Pessoa 2: " + nome2 + " ( " + idade2 + " anos )");
    System.out.println("Diferença de idade: " + diferenca + " anos"); 

    scanner.close();
 }

    
}