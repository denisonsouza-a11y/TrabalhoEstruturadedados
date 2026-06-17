package RankingJogador;

public class Jogador {
	 private String nome;
	    private int pontuacao;
	    private int faseAlcancada;
	    private int tempoDeJogo; 
	 
	    public Jogador(String nome, int pontuacao, int faseAlcancada, int tempoDeJogo) {
	        this.nome = nome;
	        this.pontuacao = pontuacao;
	        this.faseAlcancada = faseAlcancada;
	        this.tempoDeJogo = tempoDeJogo;
	    }
	 
	    public String getNome() {
	        return nome;
	    }
	 
	    public int getPontuacao() {
	        return pontuacao;
	    }
	 
	    public int getFaseAlcancada() {
	        return faseAlcancada;
	    }
	 
	    public int getTempoDeJogo() {
	        return tempoDeJogo;
	    }
	 
	    private String formatarTempo(int segundos) {
	        int horas = segundos / 3600;
	        int minutos = (segundos % 3600) / 60;
	        int segs = segundos % 60;
	        if (horas > 0) {
	            return String.format("%dh %02dm %02ds", horas, minutos, segs);
	        }
	        return String.format("%02dm %02ds", minutos, segs);
	    }
	 
	    @Override
	    public String toString() {
	        return String.format(
	            "┌─────────────────────────────────────┐\n" +
	            "│ Nome       : %-22s │\n" +
	            "│ Pontuação  : %-22d │\n" +
	            "│ Fase       : %-22d │\n" +
	            "│ Tempo      : %-22s │\n" +
	            "└─────────────────────────────────────┘",
	            nome, pontuacao, faseAlcancada, formatarTempo(tempoDeJogo)
	        );
	    }
	 
	    public String toStringLinha(int posicao) {
	        return String.format("  %3d° | %-20s | %8d pts | Fase %-3d | %s",
	            posicao, nome, pontuacao, faseAlcancada, formatarTempo(tempoDeJogo));
	    }

}
