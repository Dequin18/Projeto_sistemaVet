package Classes;

public class Agendamentos {

    private String Data_Agendada;
    private String Horario_Agendado;
    private Animal Ani;
    private Veterinario V1;
    private Tutores T1;
    private Controle_procedimentos CP1;

    public Agendamentos() {}

    public Agendamentos(String data_Agendada, String horario_Agendado,
            Animal ani, Veterinario v1, Tutores t1,
            Controle_procedimentos cP1) {

        Data_Agendada = data_Agendada;
        Horario_Agendado = horario_Agendado;
        Ani = ani;
        V1 = v1;
        T1 = t1;
        CP1 = cP1;
    }

    public String getData_Agendada() {
        return Data_Agendada;
    }

    public void setData_Agendada(String data_Agendada) {
        Data_Agendada = data_Agendada;
    }

    public String getHorario_Agendado() {
        return Horario_Agendado;
    }

    public void setHorario_Agendado(String horario_Agendado) {
        Horario_Agendado = horario_Agendado;
    }

    public Animal getAni() {
        return Ani;
    }

    public void setAni(Animal ani) {
        Ani = ani;
    }

    public Veterinario getV1() {
        return V1;
    }

    public void setV1(Veterinario v1) {
        V1 = v1;
    }

    public Tutores getT1() {
        return T1;
    }

    public void setT1(Tutores t1) {
        T1 = t1;
    }

    public Controle_procedimentos getCP1() {
        return CP1;
    }

    public void setCP1(Controle_procedimentos cP1) {
        CP1 = cP1;
    }

    public void mostrarDados() {
        System.out.println("Data agendada: " + Data_Agendada);
        System.out.println("Horario: " + Horario_Agendado);

        if (Ani != null) {
            System.out.println("Animal: " + Ani.getNome_Animal());
        }

        if (V1 != null) {
            System.out.println("Veterinario: " + V1.getNome_Veterinario());
        }

        if (T1 != null) {
            System.out.println("Tutor: " + T1.getNome());
        }

        if (CP1 != null) {
            System.out.println("Procedimentos previstos:");
            CP1.mostrarProcedimentos();
        }
    }
}
