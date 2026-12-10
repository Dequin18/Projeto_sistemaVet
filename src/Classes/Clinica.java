package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Clinica {

private Historico h1;
private Tutores t1;

private List<Tutores> ListaTutores;
private List<Registro_consulta> Historico;	
public Clinica() {
	
	h1 = new Historico();
	ListaTutores = new ArrayList<Tutores>();
	
}


public void criarPessoa() {
	Scanner ler = new Scanner(System.in);
	
	
	
	System.out.println("Digite o nome");
	String nome = ler.nextLine();
	System.out.println("Digite o cpf");
	String cpf = ler.nextLine();
	System.out.println("Digite o telefone");
	String telefone = ler.nextLine();
	
	t1 = new Tutores(nome, cpf, telefone);
	ListaTutores.add(t1);
	System.out.println(ListaTutores.toString());
}

public void AdicionarAnimais(String nome) {
	Scanner ler = new Scanner(System.in);
	for(Tutores i : ListaTutores) {
		if(i.getNome().equalsIgnoreCase(nome)) {
			System.out.println("ola");
			String neme = ler.nextLine();
			String raca = ler.nextLine();
			int idade = ler.nextInt();
			double peso = ler.nextDouble();
			String tipo = ler.nextLine();
			
			i.AddAnimais(neme, raca, idade, peso, tipo);
			i.ListarAnimais();
			
		} else {
			System.out.println("TUtor nao existe nao existe");
		}
		
	}
	
	
	
}

public void RegistrarConsultas(String nome) {
	Scanner ler = new Scanner(System.in);
	String horario = null;
	String data2 = null;
	String obs = null;
	Controle_procedimentos control;
	String it;
	
 for (Tutores i : ListaTutores) {
	 if(i.buscarAni(nome) != null) {
		 Animal anim = i.buscarAni(nome);
		 
		 System.out.println("Digite o horario da consulta: ");
		 horario = ler.nextLine();
		 System.out.println("Digite a data da consulta: ");
		 data2= ler.nextLine();
		 System.out.println("Digite a observacao da consulta: ");
		 obs= ler.nextLine();
		 Registro_consulta rg = new Registro_consulta(horario, data2, obs);
		 
		 do {
				System.out.println("Nome do procedimento:");
				String nomeP = ler.nextLine();
				System.out.println("Digite o valor:");
				double valor = ler.nextDouble();
				System.out.println("Observações do procedimento: ");
				ler.nextLine();
				String Obs = ler.nextLine();
				
				control = new Controle_procedimentos(nomeP, valor, Obs);
				rg.adicionarProcedimento(control);
				System.out.println("Deseja adicionar um procedimento? S/N");
				it = ler.nextLine();
				
			} while (it.equalsIgnoreCase("s"));
		 anim.AddConsulta(rg);
		 h1.AdicionarRegistro(rg);
		
	 }
	 
 }
}

	public void rotina() {
	Scanner ler = new Scanner(System.in);
 int op;
	
	
	do {
	System.out.println("SISTEMA CLINICA");
	System.out.println("-------------------------");
	System.out.println("1- Cadastrar tutor");
	System.out.println("2- Cadastrar Animal");
	System.out.println("3- Registrar consulta");
	System.out.println("4- Historico de consultas");
	System.out.println("5- Sair");
	System.out.println("Escolha uma opçcao: ");	
op = ler.nextInt();
		switch (op) {
		case 1: 
			criarPessoa();

			

			

			break;
		case 2:
			System.out.println("Digite o nome do instrutor do animal: ");
			ler.nextLine();
			String name = ler.nextLine();
			AdicionarAnimais(name);
					break;
		case 3: 
			System.out.println("Digite o nome do animal: ");
			String nome_Animal = ler.nextLine();
			
			RegistrarConsultas(nome_Animal);
			
			break;
		case 4: 
			h1.MostrarHistorico();
			break;
		case 5:
            System.out.println("Saindo...");
            break;		
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + op);
		}
		
		
		
	} while (op != 5);
	
	}
}
