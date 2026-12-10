package Classes;

import java.util.Scanner;

public class Clinica {
private Registro_consulta consults;
private Historico h1;
	
public Clinica() {
	consults = new Registro_consulta(null, null, null, null);
	h1 = new Historico();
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
	System.out.println("Escolha uma opçcao: ");	
op = ler.nextInt();
		switch (op) {
		case 1: 
			
			break;
		case 2: 
		
			break;
		case 3: 
			consults.Rotina();
			h1.AdicionarRegistro(consults);
			
			break;
		case 4: 
			h1.MostrarHistorico();
			break;
		case 5: 
			
			break;
						
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + op);
			
		
		}
		
		
		
	} while (op < 5);
	
	}
}
