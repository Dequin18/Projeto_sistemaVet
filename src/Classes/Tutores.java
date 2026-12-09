package Classes;

import java.util.ArrayList;

public class Tutores {

    private String nome;
    private int idade;
    private ArrayList<Animal> animais;

    public Tutores() {
        animais = new ArrayList<Animal>();
    }

    public Tutores(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        animais = new ArrayList<Animal>();
    }

    public Tutores(String nome, int idade, Animal animal) {
        this(nome, idade);

        if (animal != null) {
            adicionarAnimal(animal);
        }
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

    public ArrayList<Animal> getAnimais() {
        return new ArrayList<Animal>(animais);
    }

    public void adicionarAnimal(Animal animal) {
        if (animal != null) {

            if (animal.getTutor() == null || animal.getTutor() == this) {

                if (!animais.contains(animal)) {
                    animais.add(animal);
                }

                animal.vincularTutor(this);
            }
        }
    }

    public void removerAnimal(Animal animal) {
        if (animal != null && animais.contains(animal)) {
            animais.remove(animal);
            animal.vincularTutor(null);
        }
    }

    public void MostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);

        System.out.println("Animais do tutor:");

        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
        }

        for (Animal animal : animais) {
            System.out.println(animal.getNome_Animal());
        }
    }
}
