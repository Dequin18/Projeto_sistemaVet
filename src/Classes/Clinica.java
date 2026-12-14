package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.text.MaskFormatter;

public class Clinica {
	private final Scanner ler = new Scanner(System.in);
	private Historico h1;
	private List<Tutor> ListaTutores;

	public Clinica() {
		this.h1 = new Historico();

		this.ListaTutores = new ArrayList<Tutor>();

	}
	
	
	
private String LerTelefone() {
	while(true) {
		String telefone = ler.nextLine();
		String telefoneFormato = telefone.replaceAll("[^0-9]", "");
		
		if(telefoneFormato.length() == 11) {
			return telefoneFormato.replaceAll("(\\d{2})(\\d{5})(\\d{4})","($1) $2-$3");
		} else {
			System.out.println("Numero de telefone invalido!");
		}
	}
}

private String lerTexto() {
	while(true) {
		String Texto = ler.nextLine().trim();
		
		if(!Texto.isEmpty()) {
			return Texto;
			
		}
		System.out.println("Digite um nome valido!");
	}
	
}


private void mostrarDadosTutores() {
	for(Tutor i : ListaTutores) {
	System.out.println("----------------------------");
	System.out.println(" Dados dos tutores ");
	System.out.println("Nome do tutor: " + i.getNome());
	System.out.println("CPF do tutor: " + i.getCpf());
	System.out.println("Telefone do tutor: " + i.getTelefone());
	System.out.println("Animais cadastrados: ");
	i.listarAnimais();
	
	
	}
	
}

private String lerEFormatarCpf() {
    while (true) {
      
        String entrada = ler.nextLine();

    
        String cpfLimpo = entrada.replaceAll("[^0-9]", "");

       
        if (cpfLimpo.length() == 11) {
           
            return cpfLimpo.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
        } else {
            System.out.println("Erro: O CPF precisa ter 11 números!");
        }
    }
}

	public void criarPessoa() {
		Tutor t1;
		System.out.println("Digite o nome");
		String nome = lerTexto();
		System.out.println("Digite o cpf");
		String cpf = lerEFormatarCpf();
		System.out.println("Digite o telefone");
		String telefone = LerTelefone();
		t1 = new Tutor(nome, cpf, telefone);
		ListaTutores.add(t1);

		
	
	}

	public void adicionarAnimais(String nome) {

		for (Tutor i : ListaTutores) {
			if (i.getNome().equalsIgnoreCase(nome)) {
				System.out.println("Digite o nome do animal");
				String neme = lerTexto();
				System.out.println("Digite a raca do animal");
				String raca = lerTexto();
				System.out.println("Digite a idade do animal");
				int idade = ler.nextInt();
				//criar verificacao de numero;
				System.out.println("Digite o peso do animal");
				double peso = ler.nextDouble();
				ler.nextLine();
				System.out.println("Digite o tipo de animal");
				String tipo = lerTexto();

				i.addAnimais(neme, raca, idade, peso, tipo);
				i.listarAnimais();
				return;
			}
		}
		System.out.println("Tutor nao existe nao existe");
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

				obs = lerTexto();
				RegistroConsulta rg = new RegistroConsulta(horario, data2, obs);

				do {
					System.out.println("Nome do procedimento:");
					String nomeP = lerTexto();
					System.out.println("Digite o valor:");
					double valor = ler.nextDouble();
					System.out.println("Observações do procedimento: ");
					ler.nextLine();
					String Obs = lerTexto();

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
					break;
				}
			}
		}
		if (achou == false)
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
			System.out.println("5- Historico de cadastros");
			System.out.println("6- Sair");
			System.out.println("Escolha uma opçcao: ");
			op = ler.nextInt();
			ler.nextLine();
			switch (op) {
			
			case 1:
				criarPessoa();
				break;
				
			case 2:
			    if (ListaTutores.isEmpty()) {
			        System.out.println("Nenhum tutor cadastrado ainda.");
			    } else {
			        for (Tutor i : ListaTutores) {
			            System.out.println("Tutores cadastrados: " + i.getNome());
			        }
			    }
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
					ler.nextLine(); 
					for (Tutor tutor : ListaTutores) {
						tutor.listarAnimais();
						
						}
					System.out.println("Digite o nome do animal: ");

					String nome_Animal2 = ler.nextLine();
					mostrarHistoricoAnimal(nome_Animal2);
				break;		
				default:
					System.out.println("Digite uma opcao valida");
				}		
				break;
			
			case 5:
				mostrarDadosTutores();
				
				break;
			case 6:
				System.out.println("Saindo...");
				break;

			default:
				System.out.println("Opcao invalida!");
			}

		} while (op != 6);

	}
}
