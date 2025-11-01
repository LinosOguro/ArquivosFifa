package view;

import java.io.*;
import java.util.*;
import controller.FifaController;
import controller.IFifaController;
import model.estrutura.CircularDupla;
import model.estrutura.Stack;
import model.estrutura.No;

public class Principal {
	
	private static int contarPilhaSemPerder(Stack<String> pilha) {
        int count = 0;
        Stack<String> temp = new Stack<>();
        No<String> node = pilha.pop();

        // desempilha pra contar, guardando em temp
        while (node != null) {
            temp.push(node.getValor());
            count++;
            node = pilha.pop();
        }

        // restaura pilha original
        node = temp.pop();
        while (node != null) {
            pilha.push(node.getValor());
            node = temp.pop();
        }

        return count;
    }

	public static void main(String[] args) {
		
		IFifaController fCont = new FifaController();
		String caminho = "C:\\TEMP";
		String nome = "data.csv";
		
		try {
			System.out.println("=== Empilhando jogadores brasileiros ===");
            Stack<String> pilha = fCont.empilhaBrasileiros(caminho, nome);
            
            int totalBrasileiros = contarPilhaSemPerder(pilha);
            System.out.println("Total de brasileiros empilhados: " + totalBrasileiros);

            System.out.println("\n=== Bons brasileiros com Overall maior que 80 ===");
            fCont.desempilhaBonsBrasileiros(pilha);

            System.out.println("\n=== Gerando lista de revelações menores 20 anos ===");
            CircularDupla<String> revelacoes = fCont.listaRevelacoes(caminho, nome);
            System.out.println("Total de revelações encontradas: " + revelacoes.total());

            System.out.println("\n=== Revelações com Overall entre 80 e 82 ===");
            fCont.buscaListaBonsJovens(revelacoes);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
