package Classes;

public class Veterinario {

    private String nome_Veterinario;
    private int Idade;
    private String Especialidade;

    public Veterinario() {
    }

    public Veterinario(String nome_Veterinario, int idade, String especialidade) {
        this.nome_Veterinario = nome_Veterinario;
        Idade = idade;
        Especialidade = especialidade;
    }

    public String getNome_Veterinario() {
        return nome_Veterinario;
    }

    public void setNome_Veterinario(String nome_Veterinario) {
        this.nome_Veterinario = nome_Veterinario;
    }

    public int getIdade() {
        return Idade;
    }

    public void setIdade(int idade) {
        Idade = idade;
    }

    public String getEspecialidade() {
        return Especialidade;
    }

    public void setEspecialidade(String especialidade) {
        Especialidade = especialidade;
    }

    public void mostrarDados() {
        System.out.println("Veterinario: " + nome_Veterinario);
        System.out.println("Idade: " + Idade);
        System.out.println("Especialidade: " + Especialidade);
    }
}
