package controller;

public class QuantidadeParesRecursivoController {

	public QuantidadeParesRecursivoController() {
		super();
	}

	public int contarPares(int[] vetor, int posicaoAtual) {
		if (posicaoAtual < 0) {
			return 0;
		}
		if (vetor[posicaoAtual] % 2 == 0) {
			return 1 + contarPares(vetor, posicaoAtual - 1);
		} else {
			return contarPares(vetor, posicaoAtual - 1);
		}
	}
}