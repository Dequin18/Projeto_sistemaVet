package Classes;

public class Tutores {
private String nome;
private int idade;
private Animal animal;
public Tutores(String nome, int idade, Animal animal) {
	
	this.nome = nome;
	this.idade = idade;
	this.animal = animal;
}
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public int getIdade() {
	return idade;
}
public void setIdade(int idade) {
	this.idade = idade;
}

public void MostrarInformacoes() {
	System.out.println(nome + idade + animal.getNome_Animal());
}

	
	
}
