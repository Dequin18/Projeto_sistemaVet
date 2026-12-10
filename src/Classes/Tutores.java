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

public void rotina() {
	
	Tutores nome;
	nome = new Tutores();
	
	
	
	Scanner ler = new Scanner(System.in);
	
System.out.println("Digite o nome do tutor");


System.out.println("Digite o cpf");
ler.nextLine();
CPF = ler.nextLine();

System.out.println("Digite o telefone:");
Telefone = ler.nextLine();

teste.add(this);

System.out.println(teste.toString());

	
}
// NOME DO TUTOR E DPS CRIAR O ANIMAL COM BASE NO TUTOR, BUSCAR O TUTOR E DPS EU CRIO ANIMAL

public String toString() {
	
	return nome;
}

public void RotinaAnimal() {
	Scanner ler = new Scanner(System.in);
	
	
	System.out.println("digite o nome do animal: ");
	String neme = ler.nextLine();
	
	System.out.println("digite a raca: ");
	ler.nextLine();
	String raca = ler.nextLine();
	
	System.out.println("digite a idade: ");
	int idade = ler.nextInt();
	
	System.out.println("Digite o peso: ");
	int peso = ler.nextInt();
	System.out.println("CPF: ");
	String CPF = ler.nextLine();
	this.AddAnimais(neme, raca, idade, peso, CPF);
	
	
	
	
	
}

	









}
    
