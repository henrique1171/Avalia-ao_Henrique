package avalicao_Henrique;

import java.util.Scanner;

public class QUESTAO3{

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            String continuar;
            int totalAlunos = 0;
            int aprovados = 0;
            int reprovados = 0;
            int exame = 0;
            double somaDasMedias = 0.0;
            double maiorMedia = -1.0;
            String nomeMaiorMedia = "";
            double menorMedia = 11.0;
            String nomeMenorMedia = "";

            do {

                System.out.print("Digite o nome do aluno: ");
                String nome = scanner.nextLine();

                double nota1 = 0.0;
                double nota2 = 0.0;

                boolean notaInvalida = true;
                while (notaInvalida) {
                    System.out.print("Digite a 1ª nota (0.0 a 10.0): ");
                    if (scanner.hasNextDouble()) {
                        nota1 = scanner.nextDouble();
                        if (nota1 >= 0.0 && nota1 <= 10.0) {
                            notaInvalida = false;
                        } else {
                            System.out.println(">> ERRO: Nota fora do intervalo. Digite entre 0.0 e 10.0.");
                        }
                    } else {
                        System.out.println(">> ERRO: Entrada inválida. Digite um valor numérico.");
                        scanner.next();
                    }
                }
                scanner.nextLine();

                notaInvalida = true;
                while (notaInvalida) {
                    System.out.print("Digite a 2ª nota (0.0 a 10.0): ");
                    if (scanner.hasNextDouble()) {
                        nota2 = scanner.nextDouble();
                        if (nota2 >= 0.0 && nota2 <= 10.0) {
                            notaInvalida = false;
                        } else {
                            System.out.println(">> ERRO: Nota fora do intervalo. Digite entre 0.0 e 10.0.");
                        }
                    } else {
                        System.out.println(">> ERRO: Entrada inválida. Digite um valor numérico.");
                        scanner.next();
                    }
                }
                scanner.nextLine();

                double media = (nota1 + nota2) / 2.0;
                String status;

                if (media >= 6.0) {
                    status = "Aprovado";
                    aprovados++;
                } else if (media > 4.0 && media < 6.0) {
                    status = "Exame";
                    exame++;
                } else {
                    status = "Reprovado";
                    reprovados++;
                }

                System.out.printf("\n%s a média: %.2f\n", nome, media);
                System.out.println("Status: " + status);

                totalAlunos++;
                somaDasMedias += media;

                if (media > maiorMedia) {
                    maiorMedia = media;
                    nomeMaiorMedia = nome;
                }

                if (media < menorMedia) {
                    menorMedia = media;
                    nomeMenorMedia = nome;
                }

                System.out.print("Deseja inserir dados de outro aluno? (S/N): ");
                continuar = scanner.nextLine().trim().toUpperCase();

            } while (continuar.equals("S"));

            scanner.close();


            System.out.println("        ESTATÍSTICAS FINAIS             ");


            if (totalAlunos > 0) {

                System.out.println("Total de alunos processados: " + totalAlunos);

                System.out.println("\n--- Contagem de Status ---");
                System.out.println("Aprovados: " + aprovados);
                System.out.println("Reprovados: " + reprovados);
                System.out.println("Exame: " + exame);

                double mediaDaClasse = somaDasMedias / totalAlunos;
                System.out.printf("\nMédia da classe: %.2f\n", mediaDaClasse);

                System.out.println("\n--- Alunos de Destaque ---");
                System.out.printf("Aluno com MAIOR média: %s (Média: %.2f)\n", nomeMaiorMedia, maiorMedia);
                System.out.printf("Aluno com MENOR média: %s (Média: %.2f)\n", nomeMenorMedia, menorMedia);

            } else {
                System.out.println("Nenhum aluno foi inserido para calcular as estatísticas.");
            }

        }
    }
