package Classes;

import java.util.ArrayList;
import java.util.List;

public class Controle_procedimentos {

    private String nome;
    private double valor;
    private String observar;
	public Controle_procedimentos(String nome, double valor, String observar) {
		super();
		this.nome = nome;
		this.valor = valor;
		this.observar = observar;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getValor() {
		return valor;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}
	public String getObservar() {
		return observar;
	}
	public void setObservar(String observar) {
		this.observar = observar;
	}
    public String toString() {
    	return "\nNome do procedimento: " + nome + "\nValor do procedimento: R$ " + valor + "\nObservacao do procedimento: " + observar; 
    }
    
    
}
