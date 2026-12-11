package Classes;

import java.util.ArrayList;
import java.util.List;


public class Registro_consulta {
    
    private String Horario;
    private String data;
    private Controle_procedimentos control;
    private String Observacoes;
    private List<Controle_procedimentos> procedimentos_feitos;
    
    
	public Registro_consulta(String horario, String data, String observacoes) {
		super();
		this.Horario = horario;
		this.data = data;
		this.Observacoes = observacoes;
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

	public String toString() {
		return "\nData: " + data + "\nHorario: " + Horario + "\nProcedimentos feitos:" + procedimentos_feitos + "\nObservacoes: " + Observacoes;
	}
    

  


        
    };

