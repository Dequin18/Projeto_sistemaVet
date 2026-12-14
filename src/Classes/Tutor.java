package Classes;

import java.util.ArrayList;
import java.util.List;


public class Tutor {

    private String nome;
    private String cpf;
    private String telefone;
    private Animal ani;
    private List<Animal> meusAnimais;
    
	public Tutor(String nome, String cPF, String telefone) {
		super();
		this.nome = nome;
		this.cpf = cPF;
		this.telefone = telefone;
		meusAnimais = new ArrayList<Animal>();

	}
public Tutor() {
	 this.meusAnimais = new ArrayList<>();
}
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cPF) {
		cpf = cPF;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
   

public void addAnimais(String nome_Animal, String raça, int idade,double peso, String tipo_Animal) {
	ani = new Animal(nome_Animal, raça, idade, peso, tipo_Animal);
	meusAnimais.add(ani);
	
	}
	
public void removeAnimais(String name) {
		if(meusAnimais.removeIf(ani -> ani.getNomeAnimal().equalsIgnoreCase(name))) {
			System.out.println("Animal removido com sucesso");
		}
		else {
			System.out.println("Animal nao encontrado");
		}
	}

public void listarAnimais() {
	System.out.println(meusAnimais.toString());
}

public Animal buscarAni(String name){
	for(Animal ani : meusAnimais) {
		if(ani.getNomeAnimal().equalsIgnoreCase(name)) {
			return ani;
		}
	}
	return null;
}

public String toString() {
	
	return nome;
}








}
    
