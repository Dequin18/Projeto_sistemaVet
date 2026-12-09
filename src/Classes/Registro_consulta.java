package Classes;

public class Registro_consulta {
private Animal animal;
private Veterinario vet;
private Controle_procedimentos Controle;
private String Horario;
private String data;
private String Observacoes;
public Registro_consulta(Animal animal, Veterinario vet, Controle_procedimentos controle, String horario, String data,
		String observacoes) {
	super();
	this.animal = animal;
	this.vet = vet;
	Controle = controle;
	Horario = horario;
	this.data = data;
	Observacoes = observacoes;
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


}
