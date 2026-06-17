package RankingJogador;

public class ArvoreBinaria {

    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }


    public void inserir(Jogador jogador) {
        raiz = inserirRecursivo(raiz, jogador);
    }

    private No inserirRecursivo(No no, Jogador jogador) {
        if (no == null) {
            return new No(jogador);
        }

        if (jogador.getPontuacao() < no.jogador.getPontuacao()) {
            no.esquerda = inserirRecursivo(no.esquerda, jogador);
        } else if (jogador.getPontuacao() > no.jogador.getPontuacao()) {
            no.direita = inserirRecursivo(no.direita, jogador);
        } else {
        	
            System.out.println("  ⚠  Já existe um jogador com pontuação " + jogador.getPontuacao()
                    + ". Substituindo registro...");
            no.jogador = jogador;
        }
        return no;
    }


    public Jogador buscarPorPontuacao(int pontuacao) {
        No resultado = buscarRecursivo(raiz, pontuacao);
        return resultado != null ? resultado.jogador : null;
    }

    private No buscarRecursivo(No no, int pontuacao) {
        if (no == null) {
            return null;
        }
        if (pontuacao == no.jogador.getPontuacao()) {
            return no;
        }
        if (pontuacao < no.jogador.getPontuacao()) {
            return buscarRecursivo(no.esquerda, pontuacao);
        }
        return buscarRecursivo(no.direita, pontuacao);
    }


    public boolean remover(int pontuacao) {
        if (buscarPorPontuacao(pontuacao) == null) {
            return false;
        }
        raiz = removerRecursivo(raiz, pontuacao);
        return true;
    }

    private No removerRecursivo(No no, int pontuacao) {
        if (no == null) {
            return null;
        }

        if (pontuacao < no.jogador.getPontuacao()) {
            no.esquerda = removerRecursivo(no.esquerda, pontuacao);
        } else if (pontuacao > no.jogador.getPontuacao()) {
            no.direita = removerRecursivo(no.direita, pontuacao);
        } else {

            if (no.esquerda == null && no.direita == null) {
                return null;
            }

            if (no.esquerda == null) {
                return no.direita;
            }

          
            if (no.direita == null) {
                return no.esquerda;
            }

           
            No sucessor = encontrarMinimo(no.direita);
            no.jogador = sucessor.jogador;
            no.direita = removerRecursivo(no.direita, sucessor.jogador.getPontuacao());
        }
        return no;
    }

    private No encontrarMinimo(No no) {
        while (no.esquerda != null) {
            no = no.esquerda;
        }
        return no;
    }

    private No encontrarMaximo(No no) {
        while (no.direita != null) {
            no = no.direita;
        }
        return no;
    }

   
    public void emOrdem() {
        if (raiz == null) {
            System.out.println("  A árvore está vazia.");
            return;
        }
        Contador contador = new Contador();
        emOrdemRecursivo(raiz, contador);
    }

    private void emOrdemRecursivo(No no, Contador contador) {
        if (no == null) return;
        emOrdemRecursivo(no.esquerda, contador);
        contador.valor++;
        System.out.println(no.jogador.toStringLinha(contador.valor));
        emOrdemRecursivo(no.direita, contador);
    }

   
    public void preOrdem() {
        if (raiz == null) {
            System.out.println("  A árvore está vazia.");
            return;
        }
        Contador contador = new Contador();
        preOrdemRecursivo(raiz, contador);
    }

    private void preOrdemRecursivo(No no, Contador contador) {
        if (no == null) return;
        contador.valor++;
        System.out.println(no.jogador.toStringLinha(contador.valor));
        preOrdemRecursivo(no.esquerda, contador);
        preOrdemRecursivo(no.direita, contador);
    }


    public void posOrdem() {
        if (raiz == null) {
            System.out.println("  A árvore está vazia.");
            return;
        }
        Contador contador = new Contador();
        posOrdemRecursivo(raiz, contador);
    }

    private void posOrdemRecursivo(No no, Contador contador) {
        if (no == null) return;
        posOrdemRecursivo(no.esquerda, contador);
        posOrdemRecursivo(no.direita, contador);
        contador.valor++;
        System.out.println(no.jogador.toStringLinha(contador.valor));
    }


    public Jogador maiorPontuacao() {
        if (raiz == null) return null;
        return encontrarMaximo(raiz).jogador;
    }

    public Jogador menorPontuacao() {
        if (raiz == null) return null;
        return encontrarMinimo(raiz).jogador;
    }


    public int contarJogadores() {
        return contarRecursivo(raiz);
    }

    private int contarRecursivo(No no) {
        if (no == null) return 0;
        return 1 + contarRecursivo(no.esquerda) + contarRecursivo(no.direita);
    }


    public int altura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(No no) {
        if (no == null) return 0;
        int alturaEsq = alturaRecursiva(no.esquerda);
        int alturaDir = alturaRecursiva(no.direita);
        return 1 + Math.max(alturaEsq, alturaDir);
    }



    public boolean estaVazia() {
        return raiz == null;
    }

 

    private static class Contador {
        int valor = 0;
    }
}
