package view;

import controller.QuantidadeParesRecursivoController;

public class QuantidadeParesRecursivoView {

	public static void main(String[] args) {
		int[] vetor = { -11, 62, 32, -9, 27 };
		QuantidadeParesRecursivoController quantidadeParesRecursivo = new QuantidadeParesRecursivoController();
		System.out.println(quantidadeParesRecursivo.contarPares(vetor, vetor.length - 1));
	}
}