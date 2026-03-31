import java.util.ArrayList;
import java.util.Scanner;
//ARRAY LIST
//ArrayList <String> nomes = new ArrayList <>();
//ArrayList<String> teste = new ArrayList<>();
public class Main {
    static void main(String[] args) {

//        ArrayList<String> teste = new ArrayList<>();
//        Scanner sc = new Scanner(System.in);
//
//        String nomeUsuario = sc.next();
//
//        teste.add(nomeUsuario);
//        teste.add(0, "nomeTeste");
//        teste.add("Fernanda");
//        teste.add("Diego");
//        teste.add("Romulo");
//        teste.add("Neymar");
//
//        System.out.println(teste.size());
//
//        teste.remove("Neymar");
//        teste.remove(0);
//
//        System.out.println(teste.size());
//
//        for (String nomes : teste){
//            System.out.println(nomes);
//        }
//
//        if (teste.contains("Fernanda")){
//            System.out.println("O nome está presente na lista!");
//
//            teste.remove("Fernanda");
//        } else {
//            System.out.println("o nome não está presente na lista! ");
//        }
//
//        for (String nomes : teste){
//            System.out.println(nomes);
//        }
//
//        System.out.println("você quer remover todos os valores da lista ?");
//        String opcaoUsuario = sc.next();
//
//        if (opcaoUsuario.equals("sim")){
//            teste.clear();
//
//            System.out.println("Lista resetada com sucesso: " + teste.size());
//
//            for (String nomes : teste){
//                System.out.println(nomes);
//            }
//        }
        Scanner sc = new Scanner(System.in);
        GerenciadorLivros glivro = new GerenciadorLivros();
        boolean continuarRodando = true;

        do {
                System.out.println("\nBem vindo ao sistema de gerenciamento de livros: ");
                System.out.println("(1) - Cadastrar Livro: ");
                System.out.println("(2) - Listar Livro: ");
                System.out.println("(3) - Atualizar Livro: ");
                System.out.println("(4) - Deletar Livro: ");
                System.out.println("(5) - Sair do programa. ");

                System.out.println("Informe uma opção do menu: ");
                int opcaoUsuario = sc.nextInt();

                switch (opcaoUsuario) {
                    case 1:
                        sc.nextLine();
                        System.out.println("Bem vindo ao cadastro de livros: ");
                        System.out.print("Informe o nome do livro: ");
                        String nomeLivro = sc.nextLine();

                        glivro.CadastrarLivros(nomeLivro);
                 break;
                    case 2:
                        sc.nextLine();
                        System.out.println("Bem vindo a listagem de livros: ");
                        glivro.ListarLivros();
                        break;
                    case 3:
                        glivro.ListarLivros();
                        sc.nextLine();

                        System.out.println("Informe o numero do livro que deseja atualizar: ");
                        int indice = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Informe o novo nome do  livro: ");
                        String novoNome = sc.nextLine();

                        glivro.AtualizarLivro(indice - 1, novoNome);
                        break;
                    case 4:
                        glivro.ListarLivros();
                        sc.nextLine();

                        System.out.println("Qual índice você quer remover?");
                        int indiceRemovido = sc.nextInt();

                        glivro.DeletarLivro(indiceRemovido);
                        break;

                    default:
                        System.out.println("Obrigada por utilizar o meu sistema! ");
                        break;
                }


            }while (continuarRodando);
        sc.close();
        }

    }
