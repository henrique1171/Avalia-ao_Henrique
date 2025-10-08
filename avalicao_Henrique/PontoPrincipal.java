package avalicao_Henrique;

import java.util.Scanner;

public class PontoPrincipal {

    public static double distanciaEuclidiana(Ponto A, Ponto B) {
        return Math.sqrt(Math.pow(B.getY() - A.getY(), 2) + Math.pow(B.getX() - A.getX(), 2));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite as coordenadas do ponto A:");
        System.out.print("xA: ");
        double xa = sc.nextDouble();
        System.out.print("yA: ");
        double ya = sc.nextDouble();

        Ponto A = new Ponto(xa, ya);

        System.out.println("\nDigite as coordenadas do ponto B:");
        System.out.print("xB: ");
        double xb = sc.nextDouble();
        System.out.print("yB: ");
        double yb = sc.nextDouble();

        Ponto B = new Ponto(xb, yb);

        double distancia = distanciaEuclidiana(A, B);

        System.out.printf("\nA distância euclidiana entre A %s e B %s é: %.4f\n", A, B, distancia);

        sc.close();
    }
}

