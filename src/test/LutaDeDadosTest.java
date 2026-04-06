package test;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.meujogo.LutaDeDados;

public class LutaDeDadosTest {
	private LutaDeDados gerenciador;
	
	@BeforeEach
	public void setUp() {
		gerenciador = new LutaDeDados();
	}
	
	@Test
	public void testaInicializacao() {
		assertEquals(gerenciador.getJogador1Vida(), 100);
		assertEquals(gerenciador.getJogador2Vida(), 100);
	}
	
	@Test
	public void testaDano() {
		gerenciador.turno(10, 10);
		boolean danoJogadorUm = gerenciador.getJogador1Vida() >= 84 && gerenciador.getJogador1Vida() <= 89 ? true : false;
		boolean danoJogadorDois = gerenciador.getJogador2Vida() >= 84 && gerenciador.getJogador2Vida() <= 89 ? true : false;
		assertTrue(danoJogadorUm);
		assertTrue(danoJogadorDois);
	}
	
	@Test
	public void testaVitoria() {
		gerenciador.turno(100, 20);
		assertEquals(gerenciador.verificarVencedor(), "Jogador 1 vence e jogador 2 perde");
	}
	
	@Test
	public void testaDerrota() {
		gerenciador.turno(20, 100);
		assertEquals(gerenciador.verificarVencedor(), "Jogador 2 vence e jogador 1 perde");
	}
	
	@Test
	public void testaEmpate() {
		gerenciador.turno(100, 100);
		assertEquals(gerenciador.verificarVencedor(), "Empate");
	}
	
	@Test
	public void testaJogoEmAndamento() {
		gerenciador.turno(50, 50);
		assertEquals(gerenciador.verificarVencedor(), "Jogo em andamento");
	}
	
	@Test
	public void testaLancaDados() {
		gerenciador.turno(50, 40);
		assertEquals(gerenciador.getJogador1Vida(), 54);
		assertEquals(gerenciador.getJogador2Vida(), 44);
	}
}
