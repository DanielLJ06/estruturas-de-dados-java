import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ReHash hash = new ReHash();
        Random random = new Random(1090);

        // 90 inserções correspondem ao limite de 90% da tabela.
        for (int n = 0; n < 90; n++) {
            int chave = random.nextInt(100001);
            int posicao = hash.inserir_hashing(chave);

            if (posicao == -1) {
                System.out.println("A tabela atingiu o limite de ocupação.");
                break;
            }
        }

        System.out.println("Total de colisões: " + hash.total_colisoes);
        System.out.println("Top " + hash.quantidadeTop
                + " elementos que mais colidiram:");

        for (int p = 0; p < hash.quantidadeTop; p++) {
            System.out.println((p + 1) + "º: chave "
                    + hash.ListaDeChaves[p] + " -> "
                    + hash.ListaDeColisoes[p] + " colisões");
        }

        System.out.print("Posições livres: ");

        for (int i = 0; i < hash.tabela.length; i++) {
            if (!hash.estaOcupada(i)) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
    }
}
