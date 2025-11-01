package model.estrutura;

public class No<T> {
	
	private T valor;
	private No<T> anterior;
	private No<T> proximo;
	
	public No(T valor) {
		this.anterior = null;
		this.valor = valor;
		this.proximo = null;
	}
	
	public No(T valor, No<T> anterior) {
		this.valor = valor;
		this.anterior = anterior;
	}
	
	public T getValor() {
		return valor;
	}
	public void setValor(T valor) {
		this.valor = valor;
	}
	
	public No<T> getAnterior() {
		return anterior;
	}
	public void setAnterior(No<T> anterior) {
		this.anterior = anterior;
	}
	
	public No<T> getProximo(){
		return proximo;
	}
	
	public void setProximo(No<T> proximo) {
		this.proximo = proximo;
	}
	
	@Override
	public String toString() {
		return valor.toString();
	}
}