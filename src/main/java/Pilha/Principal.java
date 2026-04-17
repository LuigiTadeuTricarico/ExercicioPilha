package principal;

import java.util.Scanner;
import java.util.Stack;
import model.Aluno;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Aluno> pilha = new Stack<>();

        int opcao;

        do {
            System.out.println("\n===== MENU PILHA =====");
            System.out.println("1 - Empilhar Aluno");
            System.out.println("2 - Desempilhar");
            System.out.println("3 - Ver topo");
            System.out.println("4 - Mostrar pilha");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Curso: ");
                    String curso = sc.nextLine();

                    Aluno a = new Aluno(id, nome, curso);
                    pilha.push(a);

                    System.out.println("Aluno empilhado!");
                    break;

                case 2:
                    if (!pilha.isEmpty()) {
                        System.out.println("Removido: " + pilha.pop());
                    } else {
                        System.out.println("Pilha vazia!");
                    }
                    break;

                case 3:
                    if (!pilha.isEmpty()) {
                        System.out.println("Topo: " + pilha.peek());
                    } else {
                        System.out.println("Pilha vazia!");
                    }
                    break;

                case 4:
                    System.out.println("Pilha: " + pilha);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}