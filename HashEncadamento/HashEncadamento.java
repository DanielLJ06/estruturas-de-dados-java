public class HashEncadeamento {
    private static class No {
        private final int chave;
        private No proximo;

        private No(int chave) {
            this.chave = chave;
        }
    }

    private final No[] tabela;

    public HashEncadeamento(int capacidade) {
        tabela = new No[capacidade];
    }

    public int funcaoHash(int chave) {
        return (chave % tabela.length + tabela.length) % tabela.length;
    }

    public void inserir(int chave) {
        int indice = funcaoHash(chave);
        No atual = tabela[indice];

        while (atual != null) {
            if (atual.chave == chave) {
                return;
            }
            atual = atual.proximo;
        }

        No novo = new No(chave);
        novo.proximo = tabela[indice];
        tabela[indice] = novo;
    }

    /**
     * Retorna o índice da tabela onde a chave está, ou -1 se não for encontrada.
     */
    public int buscarIndice(int chave) {
        int indice = funcaoHash(chave);
        No atual = tabela[indice];

        while (atual != null) {
            if (atual.chave == chave) {
                return indice;
            }
            atual = atual.proximo;
        }

        return -1;
    }

    public boolean contem(int chave) {
        return buscarIndice(chave) != -1;
    }

    public int quantidadeEmIndice(int indice) {
        if (indice < 0 || indice >= tabela.length) {
            System.out.println("Índice fora dos limites da tabela.");
            return 0;
        }

        int quantidade = 0;
        No atual = tabela[indice];

        while (atual != null) {
            quantidade++;
            atual = atual.proximo;
        }

        return quantidade;
    }

    public void imprimir() {
        for (int i = 0; i < tabela.length; i++) {
            System.out.print(i + ": [");
            No atual = tabela[i];

            while (atual != null) {
                System.out.print(atual.chave);
                atual = atual.proximo;

                if (atual != null) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        HashEncadeamento hash = new HashEncadeamento(10);

        hash.inserir(15);
        hash.inserir(25);
        hash.inserir(-5);

        hash.imprimir();

        int indice = hash.buscarIndice(25);
        System.out.println(indice == -1
                ? "Chave não encontrada."
                : "Chave encontrada no índice " + indice);
    }
}
