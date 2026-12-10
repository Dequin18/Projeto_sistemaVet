package Classes;

import java.util.Scanner;

public class Clinica {
private Registro_consulta consults;
	
	
public Clinica() {
	consults = new Registro_consulta(null, null, null, null);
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
			break;
		case 4: 
			
			break;
		case 5: 
			
			break;
						
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + op);
			
		
		}
		
		
		
	} while (op > 5);
	
	}
}
