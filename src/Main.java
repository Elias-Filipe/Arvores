import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Arvore arvore = new Arvore();



        Scanner ia = new Scanner(System.in);
        System.out.println("Deseja já iniciar uma árvore padrão? (10, 9, 8, 5, 4)");
        String iniciarArvore = ia.nextLine();

        if(iniciarArvore.equals("sim")) {
            arvore.iniciarArvore();
            System.out.println("Sua arvore foi iniciada!");
            arvore.imprimirEmOrdem();
        }

        System.out.println("Lista de comandos: \n INCLUIR (incluir números a árvore) \n EXCLUIR (excluir números na árvore) \n BUSCA (busca um nó na árvore) \n IMPRIME PREORDEM \n IMPRIME POSORDEM \n IMPRIME EMORDEM \n FIM (finalize o programa)\n--------------------");

        Scanner scanner = new Scanner(System.in);

        while (true){
            String cmd = scanner.nextLine().trim();
            String[] comando = cmd.split(" ");

            if(comando.length == 0) {
                continue;
            }

            String ordem = comando[0].toUpperCase();

            if (ordem.equals("INCLUIR")){
                int num = Integer.parseInt(comando[1]);
                arvore.adicionar(num);
            } else if (ordem.equals("EXCLUIR")){
                int num = Integer.parseInt(comando[1]);
                arvore.remover(num);
            } else if (ordem.equals("BUSCA")) {
                int num = Integer.parseInt(comando[1]);
                arvore.imprimirNo(num);
            } else if (ordem.equals("IMPRIME")){
                String tipoImpressao = comando[1].toUpperCase();
                if (tipoImpressao.equals("PREORDEM")){
                    arvore.imprimirPreOrdem();
                } else if (tipoImpressao.equals("EMORDEM")) {
                    arvore.imprimirEmOrdem();
                } else if (tipoImpressao.equals("POSORDEM")) {
                    arvore.imprimirPosOrdem();
                }
            } else if (ordem.equals("FIM")) {
                break;
            }
        }
        scanner.close();
    }


}