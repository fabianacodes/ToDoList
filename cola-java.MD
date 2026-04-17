# 🧠 Cola Java – Projeto ToDo

## Scanner
- Criar scanner:
  `Scanner scanner = new Scanner(System.in);`
- Ler número:
  `scanner.nextInt();`
- Ler texto:
  `scanner.nextLine();`
- Limpar buffer após nextInt:
  `scanner.nextLine();`

## While
- Repetir até sair:
  `while (opcao != 0)`

## ArrayList
- Criar lista:
  `ArrayList<String> tarefas = new ArrayList<>();`
- Adicionar:
  `tarefas.add(texto);`
- Remover:
  `tarefas.remove(indice);`
- Tamanho da lista:
  `tarefas.size();`
- Verificar se está vazia:
  `tarefas.isEmpty();`
- Pegar item:
  `tarefas.get(i);`

## If / Else
- Comparar número:
  `if (opcao == 1) { ... }`

## For
- Percorrer lista:
  `for (int i = 0; i < lista.size(); i++)`

# 🧠 Cola Java — Projeto ToDoList (Console)

## 1) Estrutura básica
- Ponto de entrada do programa:
  `public static void main(String[] args)`

## 2) Scanner (entrada do usuário)
- Criar:
  `Scanner scanner = new Scanner(System.in);`
- Ler número:
  `int opcao = scanner.nextInt();`
- Ler texto:
  `String texto = scanner.nextLine();`
- Limpar buffer após `nextInt()` (evita `nextLine()` vazio):
  `scanner.nextLine();`

## 3) While (repetição)
- Repetir até sair:
  `while (opcao != 0) { ... }`
- `!=` significa “diferente de”

## 4) If / Else (decisão)
- Comparar:
  `if (opcao == 1) { ... } else if (opcao == 2) { ... } else { ... }`
- `==` significa “igual”

## 5) ArrayList (lista de tarefas)
- Criar lista:
  `ArrayList<String> tarefas = new ArrayList<>();`
- Adicionar:
  `tarefas.add(tarefa);`
- Remover por índice:
  `tarefas.remove(index);`
- Tamanho da lista:
  `tarefas.size();`
- Verificar se está vazia:
  `tarefas.isEmpty();`
- Pegar item:
  `tarefas.get(i);`

## 6) For (percorrer lista)
- Percorrer com índice:
  `for (int i = 0; i < tarefas.size(); i++) { ... }`
