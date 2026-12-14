package Classes;

import java.util.ArrayList;
import java.util.List;


public class RegistroConsulta {
    
    private String Horario;
    private String data;
    private ControleProcedimentos control;
    private String Observacoes;
    private List<ControleProcedimentos> procedimentos_feitos;
    
    
	public RegistroConsulta(String horario, String data, String observacoes) {
		super();
		this.Horario = horario;
		this.data = data;
		this.Observacoes = observacoes;
		procedimentos_feitos = new ArrayList<ControleProcedimentos>();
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
	public ControleProcedimentos getControl() {
		return control;
	}
	public void setControl(ControleProcedimentos control) {
		this.control = control;
	}
	public String getObservacoes() {
		return Observacoes;
	}
	public void setObservacoes(String observacoes) {
		Observacoes = observacoes;
	}
	public void adicionarProcedimento(ControleProcedimentos procedimento) {
        procedimentos_feitos.add(procedimento);
    }

	public String toString() {
		return "\nData: " + data + "\nHorario: " + Horario + "\nProcedimentos feitos:" + procedimentos_feitos + "\nObservacoes: " + Observacoes;
	}
    

  


        
    };

