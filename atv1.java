import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] notas = new double[8];
        double somaPrimeiroSemestre = 0;
        double somaSegundoSemestre = 0;

        // Recebendo as 8 notas bimestrais
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = input.nextDouble();
        }

        // Calculando médias semestrais
        for (int i = 0; i < 4; i++) {
            somaPrimeiroSemestre += notas[i];
        }
        for (int i = 4; i < 8; i++) {
            somaSegundoSemestre += notas[i];
        }

        double mediaPrimeiroSemestre = somaPrimeiroSemestre / 4;
        double mediaSegundoSemestre = somaSegundoSemestre / 4;

        // Calculando média final
        double mediaFinal = (mediaPrimeiroSemestre + mediaSegundoSemestre) / 2;

        // Apresentando resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Notas bimestrais:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Bimestre %d: %.2f\n", i + 1, notas[i]);
        }
        System.out.printf("Média do 1º semestre: %.2f\n", mediaPrimeiroSemestre);
        System.out.printf("Média do 2º semestre: %.2f\n", mediaSegundoSemestre);
        System.out.printf("Média final anual: %.2f\n", mediaFinal);

        input.close();
    }
}