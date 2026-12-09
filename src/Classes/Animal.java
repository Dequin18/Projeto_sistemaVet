package Classes;

import java.util.ArrayList;

public class Animal {

    private String Nome_Animal;
    private String raça;
    private int idade;
    private double peso;
    private String tipo_Animal;
    private Tutores tutor;
    private ArrayList<Veterinario> veterinarios;

    public Animal() {
        veterinarios = new ArrayList<Veterinario>();
    }

    public Animal(String nome_Animal, String raça, int idade,double peso, String tipo_Animal) {

        Nome_Animal = nome_Animal;
        this.raça = raça;
        this.idade = idade;
        this.peso = peso;
        this.tipo_Animal = tipo_Animal;

        veterinarios = new ArrayList<Veterinario>();
    }

    public Animal(String nome_Animal, String raça, int idade,double peso, String tipo_Animal, Tutores tutor) {

        this(nome_Animal, raça, idade, peso, tipo_Animal);

        if (tutor != null) {
            tutor.adicionarAnimal(this);
        }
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

    public Tutores getTutor() {
        return tutor;
    }

    public void setTutor(Tutores tutor) {
        if (tutor == null) {
            if (this.tutor != null) {
                this.tutor.removerAnimal(this);
            }
        } else {
            tutor.adicionarAnimal(this);
        }
    }

    void vincularTutor(Tutores tutor) {
        this.tutor = tutor;
    }

    public ArrayList<Veterinario> getVeterinarios() {
        return new ArrayList<Veterinario>(veterinarios);
    }

    public void adicionarVeterinario(Veterinario veterinario) {
        if (veterinario != null) {
            if (!veterinarios.contains(veterinario)) {
                veterinarios.add(veterinario);
            }
        }
    }

    public void mostrarVeterinarios() {
        if (veterinarios.isEmpty()) {
            System.out.println("Nenhum veterinario registrado.");
        }

        for (Veterinario veterinario : veterinarios) {
            System.out.println(veterinario.getNome_Veterinario());
        }
    }

    public void mostrarDados() {
        System.out.println("Nome: " + Nome_Animal);
        System.out.println("Raca: " + raça);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo: " + tipo_Animal);

        if (tutor != null) {
            System.out.println("Tutor: " + tutor.getNome());
        }
    }
}

