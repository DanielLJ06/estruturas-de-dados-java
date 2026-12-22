public class ArvoreMorse {
    private static class No {
        private String letra;
        private No esquerda;
        private No direita;
    }

    private final No raiz = new No();

    public ArvoreMorse() {
        adicionar(".-", "A");
        adicionar("-...", "B");
        adicionar("-.-.", "C");
        adicionar("-..", "D");
        adicionar(".", "E");
        adicionar("..-.", "F");
        adicionar("--.", "G");
        adicionar("....", "H");
        adicionar("..", "I");
        adicionar(".---", "J");
        adicionar("-.-", "K");
        adicionar(".-..", "L");
        adicionar("--", "M");
        adicionar("-.", "N");
        adicionar("---", "O");
        adicionar(".--.", "P");
        adicionar("--.-", "Q");
        adicionar(".-.", "R");
        adicionar("...", "S");
        adicionar("-", "T");
        adicionar("..-", "U");
        adicionar("...-", "V");
        adicionar(".--", "W");
        adicionar("-..-", "X");
        adicionar("-.--", "Y");
        adicionar("--..", "Z");

        adicionar("-----", "0");
        adicionar(".----", "1");
        adicionar("..---", "2");
        adicionar("...--", "3");
        adicionar("....-", "4");
        adicionar(".....", "5");
        adicionar("-....", "6");
        adicionar("--...", "7");
        adicionar("---..", "8");
        adicionar("----.", "9");
    }

    private void adicionar(String codigo, String letra) {
        if (codigo == null || codigo.length() == 0) {
            System.out.println("O código Morse não pode ser vazio.");
            return;
        }

        No atual = raiz;

        for (int i = 0; i < codigo.length(); i++) {
            char simbolo = codigo.charAt(i);

            if (simbolo == '.') {
                if (atual.esquerda == null) {
                    atual.esquerda = new No();
                }
                atual = atual.esquerda;
            } else if (simbolo == '-') {
                if (atual.direita == null) {
                    atual.direita = new No();
                }
                atual = atual.direita;
            } else {
                System.out.println("Use somente ponto e traço no código Morse.");
                return;
            }
        }

        atual.letra = letra;
    }

    private boolean ehEspaco(char caractere) {
        return caractere == ' '
                || caractere == '\t'
                || caractere == '\n'
                || caractere == '\r';
    }

    private String buscarLetra(String parte) {
        No atual = raiz;

        for (int i = 0; i < parte.length(); i++) {
            char simbolo = parte.charAt(i);

            if (simbolo == '.') {
                atual = atual.esquerda;
            } else if (simbolo == '-') {
                atual = atual.direita;
            } else {
                System.out.println("Código inválido: " + parte);
                return null;
            }

            if (atual == null) {
                System.out.println("Código Morse não cadastrado: " + parte);
                return null;
            }
        }

        if (atual.letra == null) {
            System.out.println("Código Morse sem letra cadastrada: " + parte);
            return null;
        }

        return atual.letra;
    }

    public String decodificar(String codigo) {
        if (codigo == null) {
            return "";
        }

        String resultado = "";
        String parte = "";

        for (int i = 0; i <= codigo.length(); i++) {
            char caractere = ' ';

            if (i < codigo.length()) {
                caractere = codigo.charAt(i);
            }

            if (i == codigo.length() || ehEspaco(caractere)) {
                if (parte.length() > 0) {
                    if (parte.equals("/")) {
                        resultado = resultado + " ";
                    } else {
                        String letra = buscarLetra(parte);

                        if (letra == null) {
                            return "";
                        }

                        resultado = resultado + letra;
                    }

                    parte = "";
                }
            } else {
                parte = parte + caractere;
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        ArvoreMorse arvore = new ArvoreMorse();

        System.out.println(arvore.decodificar("... --- ..."));
        System.out.println(arvore.decodificar(".... .-.. --- / -- ..- -. -.. ---"));
    }
}
