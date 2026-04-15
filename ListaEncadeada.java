public class ListaEncadeada {

    No inicio;
    No fim;

    public ListaEncadeada() {}

    public void inserirInicio(int valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            inicio = novo;
            fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirFim(int valor) {
        No novo = new No(valor);
        if (estaVazia()) {
            inicio = novo;
            fim = novo;
        } else {
            novo.anterior = fim;
            fim.proximo = novo;
            fim = novo;
        }
    }

    public void inserirApos(int valorProcurado, int valorInserido) {
        No alvo = buscar(valorProcurado);
        if (alvo == null) {
            return;
        }
        if (alvo == fim) {
            inserirFim(valorInserido);
        } else {
            No novo = new No(valorInserido);
            No proximo = alvo.proximo;
            novo.anterior = alvo;
            novo.proximo = proximo;
            alvo.proximo = novo;
            proximo.anterior = novo;
        }
    }

    public No buscar(int valor) {
        No atual = inicio;
        while (atual != null) {
            if (atual.valor == valor) {
                return atual;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public void removerInicio() {
        if (estaVazia()) {
            return;
        }
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
    }

    public void removerFim() {
        if (estaVazia()) {
            return;
        }
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
    }

    public void remover(int valor) {
        No alvo = buscar(valor);
        if (alvo == null) {
            return;
        }
        if (alvo == inicio) {
            removerInicio();
        } else if (alvo == fim) {
            removerFim();
        } else {
            alvo.anterior.proximo = alvo.proximo;
            alvo.proximo.anterior = alvo.anterior;
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        int count = 0;
        No atual = inicio;
        while (atual != null) {
            count++;
            atual = atual.proximo;
        }
        return count;
    }
}