package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Animal {

    private String Nome_Animal;
    private String raça;
    private String tipo_Animal;
    private int idade;
    private double peso;
    private Registro_consulta constul;
    private List<Registro_consulta> consults;
 


    public Animal(String nome_Animal, String raça, int idade,double peso, String tipo_Animal) {

        this.Nome_Animal = nome_Animal;
        this.raça = raça;
        this.idade = idade;
        this.peso = peso;
        this.tipo_Animal = tipo_Animal;
        consults = new ArrayList<Registro_consulta>();
   
    }


    public String getTipo_Animal() {
		return tipo_Animal;
		}
	public void setTipo_Animal(String tipo_Animal) {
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
 
    
    public void AddConsulta(Registro_consulta rg) {
    	consults.add(rg);
    	
    	
    	
    }
    
    public void HistoricoCOnsult() {
    	System.out.println(consults.toString());
    }
    
    public String toString() {
    	return Nome_Animal;
    	
    }

}

