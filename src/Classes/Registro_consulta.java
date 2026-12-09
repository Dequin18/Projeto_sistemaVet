package Classes;

public class Registro_consulta {

    private Animal animal;
    private Veterinario vet;
    private Controle_procedimentos Controle;
    private String Horario;
    private String data;
    private String Observacoes;

    public Registro_consulta() {}

    public Registro_consulta(Animal animal, Veterinario vet,
            Controle_procedimentos controle, String horario,
            String data, String observacoes) {

        this.animal = animal;
        this.vet = vet;
        Controle = controle;
        Horario = horario;
        this.data = data;
        Observacoes = observacoes;

        registrarAtendimento();
    }

    public void registrarAtendimento() {
        if (animal != null && vet != null) {
            animal.adicionarVeterinario(vet);
        }
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
        registrarAtendimento();
    }

    public Veterinario getVet() {
        return vet;
    }

    public void setVet(Veterinario vet) {
        this.vet = vet;
        registrarAtendimento();
    }

    public Controle_procedimentos getControle() {
        return Controle;
    }

    public void setControle(Controle_procedimentos controle) {
        Controle = controle;
    }

    public String getHorario() {
        return Horario;
    }

    public void setHorario(String horario) {
        Horario = horario;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getObservacoes() {
        return Observacoes;
    }

    public void setObservacoes(String observacoes) {
        Observacoes = observacoes;
    }

    public void mostrarDados() {

        System.out.println("REGISTRO DA CONSULTA");

        if (animal != null) {
            System.out.println("Animal: " + animal.getNome_Animal());
        }

        if (vet != null) {
            System.out.println("Veterinario: " + vet.getNome_Veterinario());
        }

        System.out.println("Data: " + data);
        System.out.println("Horario: " + Horario);
        System.out.println("Observacoes: " + Observacoes);

        if (Controle != null) {
            Controle.mostrarProcedimentos();
        }
    }
}
