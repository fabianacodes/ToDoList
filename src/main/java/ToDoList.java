// Importa a classe Scanner (serve para "ler" o que a pessoa digita no teclado)
import java.util.Scanner;

// Importa a classe ArrayList (serve para guardar uma lista de textos que pode crescer/diminuir)
import java.util.ArrayList;

public class ToDoList {

    // Ponto de entrada do programa: quando você clica em Run, o Java começa aqui
    public static void main(String[] args) {

        // Cria um "leitor" de teclado (System.in = entrada padrão do teclado)
        Scanner scanner = new Scanner(System.in);

        // Cria uma lista vazia que vai guardar as tarefas (cada tarefa é um texto - String)
        // Exemplo mental: tarefas = ["Estudar", "Comprar pão", ...]
        ArrayList<String> tarefas = new ArrayList<>();

        // Guarda a opção do menu escolhida pelo usuário
        // Começa com -1 para garantir que NÃO é 0 e o while vai entrar pelo menos uma vez
        int opcao = -1;

        // Enquanto a opção for diferente de 0, o programa continua rodando (menu infinito)
        while (opcao != 0) {

            // ======= Mostra o menu =======
            System.out.println("\n=== MENU ==="); // \n pula uma linha antes, só para ficar visualmente melhor
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Remover tarefa");
            System.out.println("0 - Sair");

            // print NÃO quebra linha: o cursor fica na frente para o usuário digitar
            System.out.print("Escolha:  ");

            // Lê um número inteiro digitado pelo usuário e guarda em 'opcao'
            opcao = scanner.nextInt();

            // ⚠️ PULO DO GATO:
            // nextInt() lê o número, mas NÃO consome o ENTER (\n) que o usuário apertou.
            // Então a gente usa nextLine() aqui para "limpar" essa quebra de linha que sobrou.
            // Isso evita que um próximo nextLine() venha vazio.
            scanner.nextLine();

            // ======= Opção 1: Adicionar tarefa =======
            if (opcao == 1) {

                // Pede a descrição da tarefa (texto)
                System.out.print("Digite a tarefa:  ");

                // Lê a linha inteira (texto) digitada pelo usuário
                String tarefa = scanner.nextLine();

                // Adiciona esse texto dentro da lista 'tarefas'
                tarefas.add(tarefa);

                // Mensagem de confirmação
                System.out.println("✅ =Tarefa adicionada!");

                // ======= Opção 2: Listar tarefas =======
            } else if (opcao == 2) {

                // Se a lista estiver vazia, não tem nada para listar
                if (tarefas.isEmpty()) {
                    System.out.println("📭 Nenhuma tarefa cadastrada.");

                } else {
                    System.out.println("📋 Suas tarefas:");

                    // Percorre a lista do índice 0 até o último índice
                    // tarefas.size() = quantidade de itens na lista
                    // Ex.: se size() = 3, os índices são 0, 1, 2
                    for (int i = 0; i < tarefas.size(); i++) {

                        // tarefas.get(i) pega o item da lista na posição i
                        // Ex.: i=0 -> primeira tarefa
                        System.out.println(i + " - " + tarefas.get(i));
                    }
                }

                // ======= Opção 3: Remover tarefa =======
            } else if (opcao == 3) {

                // Pede o índice (número) da tarefa que a pessoa quer remover
                System.out.print("Digite o número da tarefa para remover: ");

                // Lê o índice que a pessoa digitou
                int index = scanner.nextInt();

                // Validação de segurança:
                // index precisa ser >= 0 e menor que o tamanho da lista
                // Ex.: se size()=3, índices válidos: 0, 1, 2
                if (index >= 0 && index < tarefas.size()) {

                    // Remove a tarefa que está naquela posição
                    tarefas.remove(index);

                    System.out.println("🗑 Tarefa removida!");
                } else {
                    System.out.println("❌ Número inválido.");
                }

                // ⚠️ Nota:
                // Aqui a gente leu um nextInt() e NÃO limpou o buffer.
                // No seu fluxo atual isso normalmente não quebra porque você volta pro menu,
                // mas se você notar comportamento estranho depois, você pode adicionar:
                // scanner.nextLine();
                // logo após o nextInt() acima.

                // ======= Opção 0: Sair =======
            } else if (opcao == 0) {

                System.out.println("👋 Saindo do sistema...");

                // Não precisa "break" aqui porque o while vai encerrar na próxima checagem:
                // opcao != 0 -> será falso

                // ======= Qualquer outra opção =======
            } else {
                System.out.println("❌ Opção inválida.");
            }
        }

        // Fecha o scanner (boa prática para liberar recurso)
        scanner.close();
    }
}