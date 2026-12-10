package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Registro_consulta {
    
    private String Horario;
    private String data;
    private Controle_procedimentos control;
    private Historico h1;
    private String Observacoes;
    private List<Controle_procedimentos> procedimentos_feitos;
    
    
	public Registro_consulta(String horario, String data, String observacoes) {
		super();
		this.Horario = horario;
		this.data = data;
		this.Observacoes = observacoes;
		h1 = new Historico();
		procedimentos_feitos = new ArrayList<Controle_procedimentos>();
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
	public void adicionarProcedimento(Controle_procedimentos procedimento) {
        procedimentos_feitos.add(procedimento);
    }
	public void Rotina() {
		Scanner ler = new Scanner(System.in);
		String i = null;
		System.out.println("Digite a data");
		data = ler.nextLine();
		ler.nextLine();
		
		System.out.println("Digite o horario");
		Horario = ler.nextLine();
		
		
		do {
			System.out.println("Nome do procedimento:");
			String nomeP = ler.nextLine();
			System.out.println("Digite o valor:");
			double valor = ler.nextDouble();
			System.out.println("Observações do procedimento: ");
			ler.nextLine();
			String Obs = ler.nextLine();
			
			control = new Controle_procedimentos(nomeP, valor, Obs);
			procedimentos_feitos.add(control);
			System.out.println("Deseja adicionar um procedimento? S/N");
			i = ler.nextLine();
			
		} while (i.equalsIgnoreCase("s"));
		
		System.out.println("Observacoes da consulta: ");
		Observacoes = ler.nextLine();
		h1.AdicionarRegistro(this);

	}

	public String toString() {
		return "\nData: " + data + "\nHorario: " + Horario + "\nProcedimentos feitos:" + control + "\nObservacoes: " + Observacoes;
	}
    

  


        
    };

