  package avalicao_Henrique;

    import java.util.Scanner;

    public class QUESTAO2 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Digite a coordenada x0: ");
            double x0 = scanner.nextDouble();

            System.out.print("Digite a coordenada y0: ");
            double y0 = scanner.nextDouble();

            System.out.println("Reta s: ax + by + c = 0");
            System.out.print("Digite o coeficiente a: ");
            double a = scanner.nextDouble();

            System.out.print("Digite o coeficiente b: ");
            double b = scanner.nextDouble();

            System.out.print("Digite o coeficiente c: ");
            double c = scanner.nextDouble();

            if (a == 0 && b == 0) {
                System.out.println("\nERRO: Os coeficientes 'a' e 'b' não podem ser ambos zero, isso não pode ser uma reta válida.");
                scanner.close();
                return;
            }

            double numerador = Math.abs(a * x0 + b * y0 + c);
            double denominador = Math.sqrt(a * a + b * b);
            double distancia = numerador / denominador;

            System.out.println("\n- Resultado -");
            System.out.println("QUESTAO4.Ponto: P(" + x0 + ", " + y0 + ")");
            System.out.println("Reta: " + a + "x + " + b + "y + " + c + " = 0");
            System.out.printf("A distância D(P, s) é: %.4f%n", distancia);

            scanner.close();
        }
    }

