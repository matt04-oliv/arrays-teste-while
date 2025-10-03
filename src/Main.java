import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tarefas = new ArrayList<>();

        while (true){
            System.out.println("Insira a opcão abaixo");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar todas as tarefas");
            System.out.println("3 - Remover tarefa pelo nome");
            System.out.println("0 - Sair");
            int opcao = scanner.nextInt();
            if (opcao == 0){
                System.out.println("Saindo...");
                break;
            } else if (opcao == 1){
                System.out.println("Insira o nome da nova tarefa: ");
                String novaTarefa = scanner.next();
                tarefas.add(novaTarefa);
                break;
            } else if(opcao == 2){
                System.out.println(tarefas);
                break;
            } else if(opcao == 3){
                System.out.println("Insira a tarefa que gostaria de remover ");
                String removerTarefa = scanner.next();
                tarefas.remove(removerTarefa);
                break;
            } else {
                System.out.println("Valor inválido");
                break;
            }












        }
    }
}
