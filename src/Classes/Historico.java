package Classes;

public class Historico {

    private String Nome_Animal;
    private String Data_Consulta;
    private String Nome_Veterinario;
    private Registro_consulta RG1;

    public Historico() {
    }

    public Historico(String Nome_Animal, String Data_consulta,
            String Nome_Veterinario, Registro_consulta r1) {

        this.Nome_Animal = Nome_Animal;
        this.Data_Consulta = Data_consulta;
        this.Nome_Veterinario = Nome_Veterinario;
        this.RG1 = r1;
    }

    public Historico(Registro_consulta registro) {

        if (registro != null) {
            RG1 = registro;

            if (registro.getAnimal() != null) {
                Nome_Animal = registro.getAnimal().getNome_Animal();
            }

            Data_Consulta = registro.getData();

            if (registro.getVet() != null) {
                Nome_Veterinario = registro.getVet().getNome_Veterinario();
            }
        }
    }

    public String getNome_Animal() {
        return Nome_Animal;
    }

    public void setNome_Animal(String nome_Animal) {
        Nome_Animal = nome_Animal;
    }

    public String getData_Consulta() {
        return Data_Consulta;
    }

    public void setData_Consulta(String data_Consulta) {
        Data_Consulta = data_Consulta;
    }

    public String getNome_Veterinario() {
        return Nome_Veterinario;
    }

    public void setNome_Veterinario(String nome_Veterinario) {
        Nome_Veterinario = nome_Veterinario;
    }

    public Registro_consulta getRG1() {
        return RG1;
    }

    public void setRG1(Registro_consulta rG1) {
        RG1 = rG1;
    }

    public void mostrarDados() {
        System.out.println("HISTORICO DE ATENDIMENTO");
        System.out.println("Animal: " + Nome_Animal);
        System.out.println("Data da consulta: " + Data_Consulta);
        System.out.println("Veterinario: " + Nome_Veterinario);

        if (RG1 != null) {
            System.out.println("Observacoes: " + RG1.getObservacoes());
        }
    }
}
