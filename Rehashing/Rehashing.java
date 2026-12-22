class ReHash {
    int[] tabela;
    boolean[] ocupada;
    int ocupado;
    int total_colisoes;

    int[] ListaDeChaves;
    int[] ListaDeColisoes;
    int quantidadeTop;

    public ReHash() {
        tabela = new int[100];
        ocupada = new boolean[100];
        ocupado = 0;
        total_colisoes = 0;

        ListaDeChaves = new int[3];
        ListaDeColisoes = new int[3];
        quantidadeTop = 0;
    }

    public int hashing(int chave) {
        int indice = chave % tabela.length;

        if (indice < 0) {
            indice = indice + tabela.length;
        }

        return indice;
    }

    public int rehashing(int indice) {
        return (indice + 1) % tabela.length;
    }

    public int inserir_hashing(int chave) {
        // Limita a tabela a 90% de ocupação.
        if (ocupado >= (tabela.length * 9) / 10) {
            return -1;
        }

        int indice = hashing(chave);
        int colisoes = 0;

        while (ocupada[indice]) {
            colisoes++;
            indice = rehashing(indice);
        }

        tabela[indice] = chave;
        ocupada[indice] = true;
        ocupado++;
        total_colisoes += colisoes;

        registrarTop3(chave, colisoes);

        return indice;
    }

    private void registrarTop3(int chave, int colisoes) {
        int limite;

        if (quantidadeTop < 3) {
            limite = quantidadeTop;
        } else {
            limite = 2;
        }

        for (int posicao = 0; posicao <= limite; posicao++) {
            if (posicao == quantidadeTop
                    || colisoes > ListaDeColisoes[posicao]) {

                int ultimaPosicao;

                if (quantidadeTop < 3) {
                    ultimaPosicao = quantidadeTop;
                } else {
                    ultimaPosicao = 2;
                }

                for (int i = ultimaPosicao; i > posicao; i--) {
                    ListaDeColisoes[i] = ListaDeColisoes[i - 1];
                    ListaDeChaves[i] = ListaDeChaves[i - 1];
                }

                ListaDeColisoes[posicao] = colisoes;
                ListaDeChaves[posicao] = chave;

                if (quantidadeTop < 3) {
                    quantidadeTop++;
                }

                return;
            }
        }
    }

    public boolean estaOcupada(int indice) {
        return ocupada[indice];
    }
}
