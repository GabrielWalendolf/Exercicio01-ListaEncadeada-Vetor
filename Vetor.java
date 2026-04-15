public class Vetor {

    private Integer[] vetor;
    private int tamanho;
    private int numElementos;

    public Vetor(int tamanho) {
        this.vetor = new Integer[tamanho];
        this.tamanho = tamanho;
        this.numElementos = 0;
    }

    // Insere no final; se cheio, dobra o tamanho do vetor
    public void inserir(int valor) {
        if (numElementos == tamanho) {
            tamanho = tamanho * 2;
            Integer[] novo = new Integer[tamanho];
            for (int i = 0; i < numElementos; i++) {
                novo[i] = vetor[i];
            }
            vetor = novo;
        }
        vetor[numElementos] = valor;
        numElementos++;
    }

    // Percorre item por item e retorna a posição; -1 se não encontrado
    public int buscar(int valor) {
        for (int i = 0; i < numElementos; i++) {
            if (vetor[i] == valor) {
                return i;
            }
        }
        return -1;
    }

    // Encontra o elemento e realoca os próximos uma posição para trás
    public boolean remover(int valor) {
        int pos = buscar(valor);
        if (pos == -1) {
            return false;
        }
        for (int i = pos; i < numElementos - 1; i++) {
            vetor[i] = vetor[i + 1];
        }
        vetor[numElementos - 1] = null;
        numElementos--;
        return true;
    }

    // Printa elemento por elemento do vetor
    public void exibir() {
        System.out.print("[");
        for (int i = 0; i < numElementos; i++) {
            System.out.print(vetor[i]);
            if (i < numElementos - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Insere na posição indicada, realocando os próximos; se cheio, dobra o tamanho
    public void inserirNaPosicao(int posicao, int valor) {
        if (numElementos == tamanho) {
            tamanho = tamanho * 2;
            Integer[] novo = new Integer[tamanho];
            for (int i = 0; i < numElementos; i++) {
                novo[i] = vetor[i];
            }
            vetor = novo;
        }
        for (int i = numElementos; i > posicao; i--) {
            vetor[i] = vetor[i - 1];
        }
        vetor[posicao] = valor;
        numElementos++;
    }

    public int getNumElementos() { return numElementos; }

    public int getTamanho() { return tamanho; }
}