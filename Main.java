public class Main {

    public static void main(String[] args) {
        testarVetor();
        System.out.println("\n" + "=".repeat(50) + "\n");
        testarListaEncadeada();
    }

    // =========================================================
    // TESTES - VETOR
    // =========================================================
    static void testarVetor() {
        System.out.println("===== TESTES: VETOR =====\n");

        Vetor v = new Vetor(3);

        // --- inserir() ---
        System.out.println("-- inserir() --");
        v.inserir(10);
        v.inserir(20);
        v.inserir(30);
        System.out.print("Após inserir 10, 20, 30: ");
        v.exibir(); // esperado: [10, 20, 30]
        System.out.println("Tamanho interno antes de dobrar: " + v.getTamanho()); // esperado: 3
        System.out.println("Num elementos antes de inserir no vetor cheio:   " + v.getNumElementos()); // esperado: 3

        // dobrar tamanho ao inserir com vetor cheio
        v.inserir(40);
        System.out.print("Após inserir 40 (dobrou para tamanho 6): ");
        v.exibir(); // esperado: [10, 20, 30, 40]
        System.out.println("Tamanho interno: " + v.getTamanho()); // esperado: 6
        System.out.println("Num elementos:   " + v.getNumElementos()); // esperado: 4

        // --- buscar() ---
        System.out.println("\n-- buscar() --");
        System.out.println("Buscar 20 (esperado: 1): " + v.buscar(20));
        System.out.println("Buscar 10 (esperado: 0): " + v.buscar(10));
        System.out.println("Buscar 99 (esperado: -1): " + v.buscar(99));

        // --- inserirNaPosicao() ---
        System.out.println("\n-- inserirNaPosicao() --");
        v.inserirNaPosicao(1, 15); // insere 15 na posição 1
        System.out.print("Após inserir 15 na posição 1: ");
        v.exibir(); // esperado: [10, 15, 20, 30, 40]

        v.inserirNaPosicao(0, 5); // insere no início
        System.out.print("Após inserir 5 na posição 0: ");
        v.exibir(); // esperado: [5, 10, 15, 20, 30, 40]

        // --- remover() ---
        System.out.println("\n-- remover() --");
        boolean removeu = v.remover(15);
        System.out.println("Remover 15 (esperado: true): " + removeu);
        System.out.print("Após remover 15: ");
        v.exibir(); // esperado: [5, 10, 20, 30, 40]

        boolean naoRemoveu = v.remover(99);
        System.out.println("Remover 99 (esperado: false): " + naoRemoveu);
        System.out.print("Vetor inalterado: ");
        v.exibir(); // esperado: [5, 10, 20, 30, 40]

        removeu = v.remover(5); // remove o primeiro
        System.out.print("Após remover o primeiro (5): ");
        v.exibir(); // esperado: [10, 20, 30, 40]

        removeu = v.remover(40); // remove o último
        System.out.print("Após remover o último (40): ");
        v.exibir(); // esperado: [10, 20, 30]
    }

    // =========================================================
    // TESTES - LISTA ENCADEADA
    // =========================================================
    static void testarListaEncadeada() {
        System.out.println("===== TESTES: LISTA ENCADEADA =====\n");

        ListaEncadeada lista = new ListaEncadeada();

        // --- estaVazia() ---
        System.out.println("-- estaVazia() --");
        System.out.println("Lista vazia? (esperado: true): " + lista.estaVazia());

        // --- inserirFim() ---
        System.out.println("\n-- inserirFim() --");
        lista.inserirFim(10);
        lista.inserirFim(20);
        lista.inserirFim(30);
        System.out.println("Após inserirFim 10, 20, 30:");
        System.out.println("  Tamanho (esperado: 3): " + lista.tamanho());
        System.out.println("  Vazia?  (esperado: false): " + lista.estaVazia());

        // --- inserirInicio() ---
        System.out.println("\n-- inserirInicio() --");
        lista.inserirInicio(5);
        System.out.println("Após inserirInicio(5):");
        System.out.println("  Tamanho (esperado: 4): " + lista.tamanho());

        // --- inserirApos() ---
        System.out.println("\n-- inserirApos() --");
        lista.inserirApos(10, 15); // insere 15 após o nó com valor 10
        System.out.println("Após inserirApos(10, 15):");
        System.out.println("  Tamanho (esperado: 5): " + lista.tamanho());

        lista.inserirApos(30, 35); // insere 35 após o último nó
        System.out.println("Após inserirApos(30, 35):");
        System.out.println("  Tamanho (esperado: 6): " + lista.tamanho());

        lista.inserirApos(99, 0); // valor não existe — não deve inserir
        System.out.println("inserirApos(99, 0) — valor inexistente:");
        System.out.println("  Tamanho (esperado: 6): " + lista.tamanho());

        // --- buscar() ---
        System.out.println("\n-- buscar() --");
        No encontrado = lista.buscar(15);
        System.out.println("Buscar 15 (esperado: não null): " + (encontrado != null ? "encontrado" : "null"));

        No naoEncontrado = lista.buscar(99);
        System.out.println("Buscar 99 (esperado: null): " + (naoEncontrado == null ? "null" : "encontrado"));

        // --- removerInicio() ---
        System.out.println("\n-- removerInicio() --");
        lista.removerInicio(); // remove 5
        System.out.println("Após removerInicio():");
        System.out.println("  Tamanho (esperado: 5): " + lista.tamanho());
        No novoInicio = lista.buscar(5);
        System.out.println("  Buscar 5 após remoção (esperado: null): " + (novoInicio == null ? "null" : "encontrado"));

        // --- removerFim() ---
        System.out.println("\n-- removerFim() --");
        lista.removerFim(); // remove 35
        System.out.println("Após removerFim():");
        System.out.println("  Tamanho (esperado: 4): " + lista.tamanho());
        No novoFim = lista.buscar(35);
        System.out.println("  Buscar 35 após remoção (esperado: null): " + (novoFim == null ? "null" : "encontrado"));

        // --- remover() ---
        System.out.println("\n-- remover() --");
        lista.remover(15); // remove do meio
        System.out.println("Após remover(15):");
        System.out.println("  Tamanho (esperado: 3): " + lista.tamanho());

        lista.remover(99); // valor inexistente — não deve alterar
        System.out.println("remover(99) — valor inexistente:");
        System.out.println("  Tamanho (esperado: 3): " + lista.tamanho());

        // --- esvaziar via remoções ---
        System.out.println("\n-- Esvaziando a lista --");
        lista.removerInicio();
        lista.removerInicio();
        lista.removerInicio();
        System.out.println("Após 3x removerInicio:");
        System.out.println("  Tamanho (esperado: 0): " + lista.tamanho());
        System.out.println("  Vazia?  (esperado: true): " + lista.estaVazia());

        // --- operações em lista vazia (não devem lançar exceção) ---
        System.out.println("\n-- Operações em lista vazia --");
        lista.removerInicio();
        lista.removerFim();
        lista.remover(10);
        System.out.println("removerInicio/Fim/remover em lista vazia: sem exceção ✓");
    }
}