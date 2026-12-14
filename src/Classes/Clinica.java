package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Clinica {
	private final Scanner ler = new Scanner(System.in);
	private Historico h1;
	private List<Tutor> ListaTutores;

	public Clinica() {
		this.h1 = new Historico();
		this.ListaTutores = new ArrayList<Tutor>();

	}

	public void criarPessoa() {
		Tutor t1;
		System.out.println("Digite o nome");
		String nome = ler.nextLine();
		System.out.println("Digite o cpf");
		String cpf = ler.nextLine();
		System.out.println("Digite o telefone");
		String telefone = ler.nextLine();
		t1 = new Tutor(nome, cpf, telefone);
		ListaTutores.add(t1);
		System.out.println(ListaTutores.toString());
	}

	public void adicionarAnimais(String nome) {

		for (Tutor i : ListaTutores) {
			if (i.getNome().equalsIgnoreCase(nome)) {
				System.out.println("Digite o nome do animal");
				String neme = ler.nextLine();
				System.out.println("Digite a raca do animal");
				String raca = ler.nextLine();
				System.out.println("Digite a idade do animal");
				int idade = ler.nextInt();
				System.out.println("Digite o peso do animal");
				double peso = ler.nextDouble();
				System.out.println("Digite o tipo de animal");
				String tipo = ler.nextLine();

				i.addAnimais(neme, raca, idade, peso, tipo);
				i.listarAnimais();
				return;
			}
		}
		System.out.println("TUtor nao existe nao existe");
	}

	public void registrarConsultas(String nome) {
		String horario = null;
		String data2 = null;
		String obs = null;
		ControleProcedimentos control;
		String it;

		for (Tutor i : ListaTutores) {
			if (i.buscarAni(nome) != null) {
				Animal anim = i.buscarAni(nome);
				System.out.println("Digite o horario da consulta: ");
				horario = ler.nextLine();
				System.out.println("Digite a data da consulta: ");
				data2 = ler.nextLine();
				System.out.println("Digite a observacao da consulta: ");
				obs = ler.nextLine();
				Registroconsulta rg = new Registroconsulta(horario, data2, obs);
				do {
					System.out.println("Nome do procedimento:");
					String nomeP = ler.nextLine();
					System.out.println("Digite o valor:");
					double valor = ler.nextDouble();
					System.out.println("Observações do procedimento: ");
					ler.nextLine();
					String Obs = ler.nextLine();

					control = new ControleProcedimentos(nomeP, valor, Obs);
					rg.adicionarProcedimento(control);
					System.out.println("Deseja adicionar um procedimento? S/N");
					it = ler.nextLine();

				} while (it.equalsIgnoreCase("s"));
				anim.AddConsulta(rg);
				h1.adicionarRegistro(rg);

			}
		}
	}// fim do metodo registrar consulta

	public void mostrarHistoricoAnimal(String nome) {
		boolean achou = false;
		for (Tutor i : ListaTutores) {
			if (i.buscarAni(nome) != null) {
				Animal anim = i.buscarAni(nome);
				if (anim != null) {
					anim.HistoricoCOnsult();
					achou = true;
				}
			}
		}
		if (!achou)
			System.out.println("Animal nao encontrado");
	}

	public void inicializarSistema() {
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
				String name = ler.nextLine();
				adicionarAnimais(name);
				break;
				
			case 3:
				System.out.println("Digite o nome do animal: ");
				String nome_Animal = ler.nextLine();
				registrarConsultas(nome_Animal);
				break;
				
			case 4:
				
				int i;
				System.out.println("1- Todas as consultas \n2- De um animal");
				i = ler.nextInt();
				switch (i) {
				case 1: 
					h1.mostrarHistorico();					
				break;
				case 2:
					String Nome_Animal2 = null;
					System.out.println("Digite o nome do animal: ");
					nome_Animal = ler.nextLine();
					mostrarHistoricoAnimal(Nome_Animal2);
				break;		
				default:
					System.out.println("Digite uma opcao valida");
				}		
				break;
			
			case 5:
				System.out.println("Saindo...");
				break;

			default:
				System.out.println("Opcao invalida!");
			}

		} while (op != 5);

	}
}
