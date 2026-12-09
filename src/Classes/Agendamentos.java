package Classes;

public class Agendamentos {
private String Data_Agendada;
private String Horario_Agendado;
private Animal Ani;
private Veterinario V1;
private Tutores T1;
private Controle_procedimentos CP1;


public Agendamentos(String data_Agendada, String horario_Agendado, Animal ani, Veterinario v1, Tutores t1,
		Controle_procedimentos cP1) {
	super();
	Data_Agendada = data_Agendada;
	Horario_Agendado = horario_Agendado;
	Ani = ani;
	V1 = v1;
	T1 = t1;
	CP1 = cP1;
}



}
