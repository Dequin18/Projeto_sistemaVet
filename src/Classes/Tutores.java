package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Tutores {

    private String nome;
    private String CPF;
    private String Telefone;
    private Animal ani;
    private List<Animal> meusAnimais;
    private List<Tutores> teste;
    
	public Tutores(String nome, String cPF, String telefone) {
		super();
		this.nome = nome;
		this.CPF = cPF;
		this.Telefone = telefone;
		meusAnimais = new ArrayList<Animal>();
		teste = new ArrayList<Tutores>();
	}
public Tutores() {
	 this.meusAnimais = new ArrayList<>();
}
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCPF() {
		return CPF;
	}

	public void setCPF(String cPF) {
		CPF = cPF;
	}

	public String getTelefone() {
		return Telefone;
	}

	public void setTelefone(String telefone) {
		Telefone = telefone;
	}
   

public void AddAnimais(String nome_Animal, String raça, int idade,double peso, String tipo_Animal) {
	ani = new Animal(nome_Animal, raça, idade, peso, tipo_Animal);
	meusAnimais.add(ani);
	
	}
	
public void RemoveAnimais(String name) {
		if(meusAnimais.removeIf(ani -> ani.getNome_Animal().equalsIgnoreCase(name))) {
			System.out.println("Animal removido com sucesso");
		}
		else {
			System.out.println("Animal nao encontrado");
		}
	}

public void ListarAnimais() {
	System.out.println(meusAnimais.toString());
}

public Animal buscarAni(String name){
	for(Animal ani : meusAnimais) {
		if(ani.getNome_Animal().equalsIgnoreCase(name)) {
			return ani;
		}
	}
	return null;
}

public String toString() {
	
	return nome;
}








}
    
