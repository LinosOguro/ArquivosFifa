package controller;

import java.io.IOException;
import model.estrutura.*;

public interface IFifaController {
	
	public Stack<String> empilhaBrasileiros(String caminho, String nome) throws IOException;
	public void desempilhaBonsBrasileiros(Stack<String> pilha) throws IOException;
	public CircularDupla<String> listaRevelacoes(String caminho, String nome) throws IOException;
	public void buscaListaBonsJovens(CircularDupla<String> lista) throws IOException;

}

