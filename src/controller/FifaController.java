package controller;

import model.estrutura.Stack;
import model.estrutura.No;

import java.io.*;

import model.estrutura.CircularDupla;

public class FifaController implements IFifaController {

	@Override
	public Stack<String> empilhaBrasileiros(String caminho, String nome) throws IOException {
		Stack<String> pilha = new Stack<>();
		File arq = new File(caminho, nome);
		if (arq.exists() && arq.isFile()) {
			FileInputStream fluxo = new FileInputStream(arq);
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			String linha = buffer.readLine();
			
			while (linha != null) {
				String[] dados = linha.split(",");
				if (dados.length > 5 && dados[5].replace("\"", "").equalsIgnoreCase("Brazil")) {
					pilha.push(linha);
				}
				linha = buffer.readLine();
			}
			buffer.close();
			leitor.close();
			fluxo.close();
		} else {
			throw new IOException("Arquivo inválido");
		}
		return pilha;
	}

	@Override
	public void desempilhaBonsBrasileiros(Stack<String> pilha) throws IOException {
		No<String> elemento = pilha.pop();
		
		while (elemento != null) {
			String linha = elemento.getValor();
			String[] dados = linha.split(",");
			try {
				int overall = Integer.parseInt(dados[7].replace("\"", ""));
				if (overall > 80) {
					String nome = dados[2].replace("\"", "");
					System.out.println(nome + " - Overall: " + overall);
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
			elemento = pilha.pop();
		}
	}

	@Override
	public CircularDupla<String> listaRevelacoes(String caminho, String nome) throws IOException {
		CircularDupla<String> lista = new CircularDupla<>();
		File arq = new File(caminho, nome);
		if (arq.exists() && arq.isFile()) {
			FileInputStream fluxo = new FileInputStream(arq);
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			String linha = buffer.readLine();
			
			while (linha != null) {
				String[] dados = linha.split(",");
				try {
					int idade = Integer.parseInt(dados[3].replace("\"", ""));
					if (idade < 20) {
						lista.append(linha);
					}
				} catch (Exception e) {
					// TODO: handle exception
				}
				linha = buffer.readLine();
			}
			buffer.close();
			leitor.close(); 
			fluxo.close();
		} else {
			throw new IOException("Arquivo inválido");
		}
		return lista;
	}

	@Override
	public void buscaListaBonsJovens(CircularDupla<String> lista) throws IOException {
		if (lista.total() == 0) {
			System.out.println("Lista vazia");
			return;
		}
		
		try {
			No<String> atual = lista.getLast();
			do {
				String linha = atual.getValor();
				String[] dados = linha.split(",");
				
				int overall = Integer.parseInt(dados[7].replace("\"", ""));
				int idade = Integer.parseInt(dados[3].replace("\"", ""));
				
				if (overall >= 80 && idade <= 20) {
					String nome = dados[2].replace("\"", "");
					System.out.println(nome + " - Idade: " + dados[3] + " - Overall: " + overall);
				}
				atual = atual.getProximo();
			} while (atual != lista.getLast());
		} catch (Exception e) {
			System.out.println("Erro ao percorrer lista: " + e.getMessage());
		}							
	}	
}
