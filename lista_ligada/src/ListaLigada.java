public class ListaLigada {

    private No inicio;
    private No fim;

    // Fila vazia
    public ListaLigada() {
        this.inicio = null;
        this.fim = null;
    }

    // ENFILEIRAR (enqueue) - insere no fim
    public boolean enqueue(No e) {
        try {
            if (isEmpty()) {
                inicio = e;
                fim = e;
            } else {
                fim.setProximo(e);
                fim = e;
            }
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    // DESENFILEIRAR (dequeue) - remove do início
    public No dequeue() {
        if (isEmpty()) {
            return null;
        }
        No temp = inicio;
        inicio = inicio.getProximo();
        temp.setProximo(null);

        if (inicio == null) { // fila ficou vazia
            fim = null;
        }
        return temp;
    }

    // Retorna primeiro elemento
    public No getInicio() {
        return inicio;
    }

    // Retorna último elemento
    public No getFim() {
        return fim;
    }

    // Verifica se está vazia
    public boolean isEmpty() {
        return inicio == null;
    }
}

