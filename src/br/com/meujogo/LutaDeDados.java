package br.com.meujogo;

import java.util.Random;

public class LutaDeDados {
	int jogador1Vida;
	int jogador2Vida;
	Random dado = new Random();
	
	public LutaDeDados () {
		this.jogador1Vida = 100;
		this.jogador2Vida = 100;
	}
	
	private int lancarDados() {
		return dado.nextInt(6, 7);
	}
	
	public String turno(int danoJogador1, int danoJogador2) {
		
		int danoJ1 = lancarDados() + danoJogador2;
		this.jogador1Vida -= danoJ1;
		
		int danoJ2 = lancarDados() + danoJogador1;
		this.jogador2Vida -= danoJ2;
		
		return "Jogador 1 causou "+danoJ2+" de dano. Jogador 2 causou "+danoJ1+" de dano";
	}
	
	public String turnoSemDado(int danoJogador1, int danoJogador2) {
		
		this.jogador1Vida -= danoJogador2;
		
		this.jogador2Vida -= danoJogador1;
		
		return "Jogador 1 causou "+danoJogador2+" de dano. Jogador 2 causou "+danoJogador1+" de dano";
	}
	
	public String verificarVencedor() {
		if (this.jogador1Vida <= 0 && this.jogador2Vida > 0) {
			return "Jogador 2 vence e jogador 1 perde";
		}
		if (this.jogador2Vida <= 0 && this.jogador1Vida > 0) {
			return "Jogador 1 vence e jogador 2 perde";
		}
		
		if (this.jogador2Vida <= 0 && this.jogador1Vida <= 0) {
			return "Empate";
		}
		
		return "Jogo em andamento";
	}
	
	public int getJogador1Vida() {
		return jogador1Vida;
	}

	public int getJogador2Vida() {
		return jogador2Vida;
	}
	
	
}
