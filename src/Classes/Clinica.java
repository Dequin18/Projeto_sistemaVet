package Classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Clinica {
private Registro_consulta consults;
private Historico h1;
private Tutores t1;
private List<Tutores> ListaTutores;
	
public Clinica() {
	consults = new Registro_consulta(null, null, null, null);
	h1 = new Historico();
	ListaTutores = new ArrayList<Tutores>();
	t1 = new Tutores(null, null, null);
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
			t1.rotina();
			
			

			

			break;
		case 2: 
			t1.RotinaAnimal();
					
			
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
