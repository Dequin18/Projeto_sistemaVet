package Classes;

public class Animal {
private String Nome_Animal;
private String raça;
private int idade;
private double peso;
private String tipo_Animal;
private Tutores tutor;

public Animal(String nome_Animal, String raça, int idade, double peso, String tipo_Animal) {
	Nome_Animal = nome_Animal;
	this.raça = raça;
	this.idade = idade;
	this.peso = peso;
	this.tipo_Animal = tipo_Animal;
}

public String getNome_Animal() {
	return Nome_Animal;
}

public void setNome_Animal(String nome_Animal) {
	Nome_Animal = nome_Animal;
}

public String getRaça() {
	return raça;
}

public void setRaça(String raça) {
	this.raça = raça;
}

public int getIdade() {
	return idade;
}

public void setIdade(int idade) {
	this.idade = idade;
}

public double getPeso() {
	return peso;
}

public void setPeso(double peso) {
	this.peso = peso;
}

public String getTipo_Animal() {
	return tipo_Animal;
}

public void setTipo_Animal(String tipo_Animal) {
	this.tipo_Animal = tipo_Animal;
}


}
