import java.util.List;
import java.util.Scanner;

public class DiarioDeFerias {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MeuDiarioDeFerias diario = new MeuDiarioDeFerias();

        int opcao = -1;

        while (opcao != 5) {

            System.out.println("\n--- DIÁRIO DE FÉRIAS ---");
            System.out.println("1. Adicionar atividade");
            System.out.println("2. Listar atividades");
            System.out.println("3. Pesquisar por tag");
            System.out.println("4. Listar por nota (decrescente)");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Descrição: ");
                        String desc = sc.nextLine();

                        System.out.print("Nota (0 a 10): ");
                        double nota = Double.parseDouble(sc.nextLine());

                        System.out.print("Tag: ");
                        String tag = sc.nextLine();

                        AtividadeDeFerias atividade = new AtividadeDeFerias(desc, nota, tag);
                        diario.adicionar(atividade);

                        System.out.println("Atividade adicionada!");
                        break;

                    case 2:
                        List<AtividadeDeFerias> lista = diario.listar();
                        for (AtividadeDeFerias a : lista) {
                            System.out.println(a);
                        }
                        break;

                    case 3:
                        System.out.print("Digite a tag: ");
                        String buscaTag = sc.nextLine();

                        List<AtividadeDeFerias> resultado = diario.pesquisarPorTag(buscaTag);
                        for (AtividadeDeFerias a : resultado) {
                            System.out.println(a);
                        }
                        break;

                    case 4:
                        List<AtividadeDeFerias> ordenadas = diario.listarOrdenadoPorNota();
                        for (AtividadeDeFerias a : ordenadas) {
                            System.out.println(a);
                        }
                        break;

                    case 5:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: entrada inválida!");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}