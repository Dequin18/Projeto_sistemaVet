package Classes;

import java.util.Scanner;

public class Registro_consulta {
    
    private String Horario;
    private String data;
    private Controle_procedimentos control;
    private String Observacoes;
	public Registro_consulta(String horario, String data, Controle_procedimentos control, String observacoes) {
		super();
		this.Horario = horario;
		this.data = data;
		this.control = control;
		this.Observacoes = observacoes;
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
	public Controle_procedimentos getControl() {
		return control;
	}
	public void setControl(Controle_procedimentos control) {
		this.control = control;
	}
	public String getObservacoes() {
		return Observacoes;
	}
	public void setObservacoes(String observacoes) {
		Observacoes = observacoes;
	}
	
	public void Rotina() {
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite a data");
		data = ler.nextLine();
		ler.nextLine();
		
		System.out.println("Digite o horario");
		Horario = ler.nextLine();
		
		
		
		System.out.println("Observacoes: ");
		Observacoes = ler.nextLine();
		
	}

	public String toString() {
		return "\nData: " + data + "\nHorario: " + Horario + "\nProcedimentos feitos:" + control + "Observacoes: " + Observacoes;
	}
    

  


        
    };

