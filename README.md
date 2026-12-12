
import java.util.ArrayList;
import java.util.Scanner;

public class Agenda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<String> telefones = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1 - Adicionar contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Buscar contato");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                nomes.add(sc.nextLine());

                System.out.print("Telefone: ");
                telefones.add(sc.nextLine());

                System.out.println("Contato adicionado!");

            } else if (opcao == 2) {
                for (int i = 0; i < nomes.size(); i++) {
                    System.out.println(nomes.get(i) + " - " + telefones.get(i));
                }

            } else if (opcao == 3) {
                System.out.print("Digite o nome: ");
                String nome = sc.nextLine();

                for (int i = 0; i < nomes.size(); i++) {
                    if (nomes.get(i).equalsIgnoreCase(nome)) {
                        System.out.println("Telefone: " + telefones.get(i));
                    }
                }
            }

        } while (opcao != 0);

        System.out.println("Agenda encerrada!");
        sc.close();
    }
}
