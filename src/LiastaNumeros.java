class NodoInt {
    int valor;
    NodoInt proximo;

    NodoInt(int valor) {
        this.valor = valor;
        this.proximo = null;
    }
}

class ListaNumeros {
    private NodoInt inicio;

    public void adicionar(int valor) {
        NodoInt novo = new NodoInt(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            NodoInt atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
    }

    public int contarMaioresQue10() {
        int cont = 0;
        NodoInt atual = inicio;
        while (atual != null) {
            if (atual.valor > 10) cont++;
            atual = atual.proximo;
        }
        return cont;
    }
}
