import java.util.HashSet;
import java.util.TreeSet;
import java.util.Scanner;
import java.util.Locale;

public class CadastroParticipantes {

    public static void main(String[] args) {

        // Cria os dois conjuntos de participantes
        HashSet<String> participantesHash = new HashSet<>();
        TreeSet<String> participantesTree = new TreeSet<>();

        // Permite receber informações digitadas pelo usuário
        Scanner entrada = new Scanner(System.in);

        int opcao = -1;

        // O menu continua aparecendo até escolher sair
        while (opcao != 0) {

            System.out.println("\n===== CADASTRO DE PARTICIPANTES =====");
            System.out.println("1 - Cadastrar participante");
            System.out.println("2 - Buscar participante");
            System.out.println("3 - Remover participante");
            System.out.println("4 - Listar participantes");
            System.out.println("5 - Mostrar quantidade");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            // Verifica qual opção o usuário escolheu
            switch (opcao) {

                case 1:
                    // CADASTRAR PARTICIPANTE
                    System.out.print("Digite o nome: ");
                    String nome = entrada.nextLine();

                    // Remove espaços e transforma em letras minúsculas
                    nome = nome.trim().toLowerCase(Locale.ROOT);

                    if (nome.isEmpty()) {
                        System.out.println("Nome inválido!");
                    } else if (participantesHash.add(nome)) {

                        participantesTree.add(nome);

                        System.out.println("Participante cadastrado!");

                    } else {
                        System.out.println("Esse participante já existe!");
                    }
                    break;

                case 2:
                    // BUSCAR PARTICIPANTE
                    System.out.print("Digite o nome para buscar: ");
                    nome = entrada.nextLine();

                    nome = nome.trim().toLowerCase(Locale.ROOT);

                    if (nome.isEmpty()) {
                        System.out.println("Nome inválido!");
                    } else if (participantesHash.contains(nome)
                            && participantesTree.contains(nome)) {

                        System.out.println("Participante encontrado!");

                    } else {
                        System.out.println("Participante não encontrado!");
                    }
                    break;

                case 3:
                    // REMOVER PARTICIPANTE
                    System.out.print("Digite o nome para remover: ");
                    nome = entrada.nextLine();

                    nome = nome.trim().toLowerCase(Locale.ROOT);

                    if (nome.isEmpty()) {
                        System.out.println("Nome inválido!");
                    } else if (participantesHash.remove(nome)) {

                        participantesTree.remove(nome);

                        System.out.println("Participante removido!");

                    } else {
                        System.out.println("Participante não encontrado!");
                    }
                    break;

                case 4:
                    // LISTAR PARTICIPANTES
                    System.out.println("\n--- HASHSET ---");
                    System.out.println(participantesHash);

                    System.out.println("\n--- TREESET ---");
                    System.out.println(participantesTree);
                    break;

                case 5:
                    // MOSTRAR QUANTIDADE DE PARTICIPANTES
                    System.out.println("Quantidade no HashSet: "
                            + participantesHash.size());

                    System.out.println("Quantidade no TreeSet: "
                            + participantesTree.size());
                    break;

                case 0:
                    System.out.println("Programa encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        // Fecha o Scanner
        entrada.close();
    }
}
