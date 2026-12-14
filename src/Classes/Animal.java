package Classes;

import java.util.ArrayList;

import java.util.List;


public class Animal {

    private String nomeAnimal;
    private String raça;
    private String tipoAnimal;
    private int idade;
    private double peso;
    private List<RegistroConsulta> consults;
 


    public Animal(String nomeAnimal, String raça, int idade,double peso, String tipoAnimal) {

        this.nomeAnimal = nomeAnimal;
        this.raça = raça;
        this.idade = idade;
        this.peso = peso;
        this.tipoAnimal = tipoAnimal;
        consults = new ArrayList<RegistroConsulta>();
   
    }


    public String getTipoAnimal() {
		return tipoAnimal;
		}
	public void setTipoAnimal(String tipo_Animal) {
		this.tipoAnimal = tipo_Animal;
	}


	public String getNomeAnimal() {
        return nomeAnimal;
    }
    public void setNomeAnimal(String nome_Animal) {
        nomeAnimal = nome_Animal;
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
 
    
    public void AddConsulta(RegistroConsulta rg) {
    	consults.add(rg);
    }
    
    public void HistoricoCOnsult() {
    	System.out.println(consults.toString());
    }
    
    public String toString() {
    	return 	"-----------------------------" +
    	"\n Tipo do animal " + tipoAnimal +
    	"\n Nome do animal" + nomeAnimal +
    	"\n Idade animal: " + idade +
    	"\n peso do animal: " + peso +
    	"\n Raça do animal: " + raça;
    	
    }

}

