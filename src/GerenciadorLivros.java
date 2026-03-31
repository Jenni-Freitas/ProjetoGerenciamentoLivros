import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorLivros {
       ArrayList<String> listalivros = new ArrayList<>();

   public void CadastrarLivros(String nomeLivro){
        try{
            listalivros.add(nomeLivro);

            System.out.printf("O livro: %s, foi cadastrado com sucesso!", nomeLivro);
        } catch (Exception error) {
            System.out.println("Erro ao cadastrar livro:" + error);
        }
   }
   public void ListarLivros(){

           for (int i = 0; i < listalivros.size(); i++){
               System.out.printf("%s - %s\n", i+1, listalivros.get(i));
           }
   }

   public void AtualizarLivro(int indice, String novoNome){
       if (indice<0 || indice >= listalivros.size()){
           System.out.println("Indice é inválido");
       }

       String valorantigo = listalivros.get(indice);
       listalivros.set(indice, novoNome);

       System.out.printf("Livro '%s' atualizado para '%s'", valorantigo, novoNome);
   }

   public void DeletarLivro(int indice){
       listalivros.remove(indice);
   }


    }


