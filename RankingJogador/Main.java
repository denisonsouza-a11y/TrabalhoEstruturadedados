package RankingJogador;

import java.util.Scanner;

public class Main {
	  private static final Scanner scanner = new Scanner(System.in);
	    private static final ArvoreBinaria arvore = new ArvoreBinaria();
	 
	    public static void main(String[] args) {
	        inserirDadosIniciais();
	 
	        int opcao;
	        do {
	            exibirMenu();
	            opcao = lerInteiro("  Escolha uma opção: ");
	            System.out.println();
	            processarOpcao(opcao);
	        } while (opcao != 11);
	 
	        scanner.close();
	    }
	 
	
	 
	    private static void exibirMenu() {
	        System.out.println();
	        System.out.println("╔══════════════════════════════════════════╗");
	        System.out.println("║       🏆  RANKING DE PONTUAÇÕES  🏆       ║");
	        System.out.println("╠══════════════════════════════════════════╣");
	        System.out.println("║  1.  Inserir jogador                     ║");
	        System.out.println("║  2.  Buscar jogador pela pontuação       ║");
	        System.out.println("║  3.  Remover jogador                     ║");
	        System.out.println("║  4.  Mostrar ranking (ordem crescente)   ║");
	        System.out.println("║  5.  Mostrar maior pontuação             ║");
	        System.out.println("║  6.  Mostrar menor pontuação             ║");
	        System.out.println("║  7.  Mostrar quantidade de jogadores     ║");
	        System.out.println("║  8.  Mostrar altura da árvore            ║");
	        System.out.println("║  9.  Exibir jogadores em pré-ordem       ║");
	        System.out.println("║  10. Exibir jogadores em pós-ordem       ║");
	        System.out.println("║  11. Encerrar sistema                    ║");
	        System.out.println("╚══════════════════════════════════════════╝");
	    }
	 
	  
	 
	    private static void processarOpcao(int opcao) {
	        switch (opcao) {
	            case 1:  inserirJogador();             break;
	            case 2:  buscarJogador();              break;
	            case 3:  removerJogador();             break;
	            case 4:  mostrarRanking();             break;
	            case 5:  mostrarMaiorPontuacao();      break;
	            case 6:  mostrarMenorPontuacao();      break;
	            case 7:  mostrarQuantidade();          break;
	            case 8:  mostrarAltura();              break;
	            case 9:  mostrarPreOrdem();            break;
	            case 10: mostrarPosOrdem();            break;
	            case 11: encerrar();                   break;
	            default:
	                System.out.println("  ❌  Opção inválida! Digite um número entre 1 e 11.");
	        }
	    }
	 
	  
	 
	    private static void inserirJogador() {
	        System.out.println("  ─── INSERIR JOGADOR ───────────────────────");
	        System.out.print("  Nome          : ");
	        String nome = scanner.nextLine().trim();
	 
	        if (nome.isEmpty()) {
	            System.out.println("  ❌  Nome não pode ser vazio.");
	            return;
	        }
	 
	        int pontuacao    = lerInteiro("  Pontuação     : ");
	        int fase         = lerInteiroPositivo("  Fase alcançada: ");
	        int tempoSegundos = lerTempo();
	 
	        Jogador jogador = new Jogador(nome, pontuacao, fase, tempoSegundos);
	        arvore.inserir(jogador);
	        System.out.println("  ✅  Jogador inserido com sucesso!");
	        System.out.println(jogador);
	    }
	 
	    private static void buscarJogador() {
	        System.out.println("  ─── BUSCAR JOGADOR ─────────────────────────");
	        int pontuacao = lerInteiro("  Pontuação a buscar: ");
	 
	        Jogador encontrado = arvore.buscarPorPontuacao(pontuacao);
	        if (encontrado != null) {
	            System.out.println("  ✅  Jogador encontrado:");
	            System.out.println(encontrado);
	        } else {
	            System.out.println("  ❌  Nenhum jogador encontrado com pontuação " + pontuacao + ".");
	        }
	    }
	 
	    private static void removerJogador() {
	        System.out.println("  ─── REMOVER JOGADOR ────────────────────────");
	        if (arvore.estaVazia()) {
	            System.out.println("  ❌  A árvore está vazia.");
	            return;
	        }
	        int pontuacao = lerInteiro("  Pontuação do jogador a remover: ");
	 
	        Jogador jogador = arvore.buscarPorPontuacao(pontuacao);
	        if (jogador == null) {
	            System.out.println("  ❌  Nenhum jogador com pontuação " + pontuacao + " encontrado.");
	            return;
	        }
	 
	        System.out.println("  Jogador a ser removido:");
	        System.out.println(jogador);
	        System.out.print("  Confirmar remoção? (s/n): ");
	        String confirmacao = scanner.nextLine().trim().toLowerCase();
	 
	        if (confirmacao.equals("s")) {
	            arvore.remover(pontuacao);
	            System.out.println("  ✅  Jogador removido com sucesso!");
	        } else {
	            System.out.println("  ↩  Remoção cancelada.");
	        }
	    }
	 
	    private static void mostrarRanking() {
	        System.out.println("  ─── RANKING (ORDEM CRESCENTE DE PONTUAÇÃO) ─");
	        if (arvore.estaVazia()) {
	            System.out.println("  A árvore está vazia.");
	            return;
	        }
	        System.out.println("  Pos | Nome                 | Pontuação    | Fase | Tempo");
	        System.out.println("  ────┼──────────────────────┼──────────────┼──────┼──────────");
	        arvore.emOrdem();
	    }
	 
	    private static void mostrarMaiorPontuacao() {
	        System.out.println("  ─── MAIOR PONTUAÇÃO ────────────────────────");
	        Jogador jogador = arvore.maiorPontuacao();
	        if (jogador != null) {
	            System.out.println("  🥇  Campeão do ranking:");
	            System.out.println(jogador);
	        } else {
	            System.out.println("  ❌  A árvore está vazia.");
	        }
	    }
	 
	    private static void mostrarMenorPontuacao() {
	        System.out.println("  ─── MENOR PONTUAÇÃO ────────────────────────");
	        Jogador jogador = arvore.menorPontuacao();
	        if (jogador != null) {
	            System.out.println("  🔻  Última posição do ranking:");
	            System.out.println(jogador);
	        } else {
	            System.out.println("  ❌  A árvore está vazia.");
	        }
	    }
	 
	    private static void mostrarQuantidade() {
	        System.out.println("  ─── QUANTIDADE DE JOGADORES ────────────────");
	        int total = arvore.contarJogadores();
	        System.out.println("  👥  Total de jogadores cadastrados: " + total);
	    }
	 
	    private static void mostrarAltura() {
	        System.out.println("  ─── ALTURA DA ÁRVORE ───────────────────────");
	        int h = arvore.altura();
	        System.out.println("  🌳  Altura da árvore: " + h + (h == 0 ? " (árvore vazia)" : ""));
	    }
	 
	    private static void mostrarPreOrdem() {
	        System.out.println("  ─── PRÉ-ORDEM ───────────");
	        if (arvore.estaVazia()) {
	            System.out.println("  A árvore está vazia.");
	            return;
	        }
	        System.out.println("  Seq | Nome                 | Pontuação    | Fase | Tempo");
	        System.out.println("  ────┼──────────────────────┼──────────────┼──────┼──────────");
	        arvore.preOrdem();
	    }
	 
	    private static void mostrarPosOrdem() {
	        System.out.println("  ─── PÓS-ORDEM ───────────");
	        if (arvore.estaVazia()) {
	            System.out.println("  A árvore está vazia.");
	            return;
	        }
	        System.out.println("  Seq | Nome                 | Pontuação    | Fase | Tempo");
	        System.out.println("  ────┼──────────────────────┼──────────────┼──────┼──────────");
	        arvore.posOrdem();
	    }
	 
	    private static void encerrar() {
	        System.out.println("  ════════════════════════════════════════════");
	        System.out.println("  🎮  Obrigado por usar o Sistema de Ranking!");
	        System.out.println("      Até a próxima partida! 👋");
	        System.out.println("  ════════════════════════════════════════════");
	    }
	 
	  
	 
	    private static void inserirDadosIniciais() {
	        arvore.inserir(new Jogador("Marta",     15200, 8,  3720));
	        arvore.inserir(new Jogador("Cristiano Ronaldo", 29800,  6,  2400));
	        arvore.inserir(new Jogador("Bruno Trigo",  22500, 12, 5400));
	        arvore.inserir(new Jogador("Vozinha",   5300,  4,  1800));
	        arvore.inserir(new Jogador("Lionel Messi", 31000, 15, 7200));
	        arvore.inserir(new Jogador("Kylian Mbappe",12700, 7,  3100));
	        arvore.inserir(new Jogador("Neymar", 3100,  2,   900));
	        System.out.println("  ✅  Sistema iniciado com 7 jogadores de exemplo.");
	    }
	 
	   
	 
	    private static int lerInteiro(String mensagem) {
	        while (true) {
	            System.out.print(mensagem);
	            String entrada = scanner.nextLine().trim();
	            try {
	                return Integer.parseInt(entrada);
	            } catch (NumberFormatException e) {
	                System.out.println("  ⚠  Valor inválido. Digite um número inteiro.");
	            }
	        }
	    }
	 
	    private static int lerInteiroPositivo(String mensagem) {
	        while (true) {
	            int valor = lerInteiro(mensagem);
	            if (valor > 0) return valor;
	            System.out.println("  ⚠  O valor deve ser maior que zero.");
	        }
	    }
	 
	    private static int lerTempo() {
	        System.out.println("  Tempo de jogo:");
	        int horas    = lerInteiroNaoNegativo("    Horas   : ");
	        int minutos  = lerInteiroNaoNegativo("    Minutos : ");
	        int segundos = lerInteiroNaoNegativo("    Segundos: ");
	 
	        while (minutos >= 60) {
	            System.out.println("  ⚠  Minutos devem ser entre 0 e 59.");
	            minutos = lerInteiroNaoNegativo("    Minutos : ");
	        }
	        while (segundos >= 60) {
	            System.out.println("  ⚠  Segundos devem ser entre 0 e 59.");
	            segundos = lerInteiroNaoNegativo("    Segundos: ");
	        }
	 
	        return horas * 3600 + minutos * 60 + segundos;
	    }
	 
	    private static int lerInteiroNaoNegativo(String mensagem) {
	        while (true) {
	            int valor = lerInteiro(mensagem);
	            if (valor >= 0) return valor;
	            System.out.println("  ⚠  O valor não pode ser negativo.");
	        }
	    }

}
