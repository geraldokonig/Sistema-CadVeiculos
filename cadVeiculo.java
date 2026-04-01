import java.util.ArrayList;
import java.util.List;

List<String> veiculos = new ArrayList<>();

void main() {
    IO.println("Bem-vindo ao Sistema CadVeiculos");
    String menu = """
            
            MENU DE OPÇÕES
            1 - Cadastrar Veículo
            2 - Listar Veículos
            3 - Buscar Veículo por Nome
            4 - Editar Veículo
            5 - Remover Veículo por Índice
            6 - Remover Veículo por Nome
            0 - Sair
            """;
    int opcao;
    
    do {
        IO.println(menu);
        opcao = Input.scanInt("Digite a opção desejada: ");
        
        switch (opcao) {
            case 1 -> {
                cadastrar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 2 -> {
                listar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 3 -> {
                buscar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 4 -> {
                editar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 5 -> {
                excluirPorIndice();
                IO.readln("Pressione Enter para Continuar");
            }
            case 6 -> {
                excluirPorNome();
                IO.readln("Pressione Enter para Continuar");
            }
            case 0 -> {
                IO.println("Volte sempre!!!");
            }
            default -> {
                IO.println("Opção Inválida");
                IO.readln("Pressione Enter para Continuar");
            }
        }
    } while (opcao != 0);
}

void cadastrar() {
    String veiculo = IO.readln("Digite o nome do novo veículo: ");
    veiculo = veiculo.trim();
    
    if (veiculo.isEmpty()) {
        IO.println("Nome do veículo inválido!");
    } else if (ehDuplicado(veiculo)) {
        IO.println("Erro: Já existe um veículo cadastrado com esse nome.");
    } else {
        veiculos.add(veiculo);
        IO.println("Veículo cadastrado com sucesso!");
    }
}

void listar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }
    
    ordenar();
    
    for (int i = 1; i <= veiculos.size(); i++) {
        IO.println(i + " - " + veiculos.get(i - 1));
    }
    
    IO.println("\nTotal de veículos cadastrados: " + veiculos.size());
}

void buscar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }

    ordenar();
    
    String nome = IO.readln("Digite o nome do veículo que deseja buscar: ").trim();
    boolean encontrado = false;
    
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            IO.println("Veículo encontrado na posição " + (i + 1) + ": " + veiculos.get(i));
            encontrado = true;
            break;
        }
    }
    
    if (!encontrado) {
        IO.println("Veículo não encontrado no sistema.");
    }
    
    IO.println("\nTotal de veículos cadastrados: " + veiculos.size());
}

void editar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia. Não há o que editar.");
        return;
    }

    listar();
    int indice = Input.scanInt("Digite o índice do veículo a ser editado: ");
    
    if (indice > veiculos.size() || indice <= 0) {
        IO.println("Veículo não encontrado.");
    } else {
        String novoNome = IO.readln("Digite o novo nome do veículo: ").trim();
        
        if (novoNome.isEmpty()) {
            IO.println("Nome do veículo inválido!");
        } else if (ehDuplicado(novoNome)) {
            IO.println("Erro: Já existe um veículo cadastrado com esse nome.");
        } else {
            veiculos.set(indice - 1, novoNome);
            IO.println("Veículo atualizado com sucesso!");
        }
    }
}

void excluirPorIndice() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }

    listar();
    int indice = Input.scanInt("Digite o índice do veículo a ser removido: ");
    
    if (indice > veiculos.size() || indice <= 0) {
        IO.println("Veículo não encontrado.");
    } else {
        veiculos.remove(indice - 1);
        IO.println("Veículo removido com sucesso!");
    }
}

void excluirPorNome() {
    if (veiculos.isEmpty()) {
        IO.println("A lista de veículos está vazia.");
        return;
    }

    String nome = IO.readln("Digite o nome do veículo a ser removido: ").trim();
    boolean removido = false;
    
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            veiculos.remove(i);
            removido = true;
            IO.println("Veículo removido com sucesso!");
            break; 
        }
    }
    
    if (!removido) {
        IO.println("Veículo não encontrado.");
    }
}

// Função que percorre a lista checando se já existe um nome igual
boolean ehDuplicado(String nome) {
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            return true; // Retorna verdadeiro se achar um nome igual
        }
    }
    return false; // Retorna falso se o laço terminar sem achar nada
}

// Função de ordenação manual baseada no algoritmo "Bubble Sort" (Ordenação por Bolha)
void ordenar() {
    for (int i = 0; i < veiculos.size() - 1; i++) {
        for (int j = 0; j < veiculos.size() - 1 - i; j++) {
            // compareToIgnoreCase retorna > 0 se a primeira String for alfabeticamente maior que a segunda
            if (veiculos.get(j).compareToIgnoreCase(veiculos.get(j + 1)) > 0) {
                // Variável auxiliar para trocar os itens de posição
                String temp = veiculos.get(j);
                veiculos.set(j, veiculos.get(j + 1));
                veiculos.set(j + 1, temp);
            }
        }
    }
}