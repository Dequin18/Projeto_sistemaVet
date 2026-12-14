package Classes;

import java.util.ArrayList;
import java.util.List;

public class Historico {

	private List<Registroconsulta> historicos;

    public Historico() {
    
        historicos = new ArrayList<Registroconsulta>();
    }
    
    public void adicionarRegistro(Registroconsulta RG1) {
   if(historicos != null) {
	   historicos.add(RG1);	
	   System.out.println("Adicionado ao historico");
   } else {
	   System.out.println("Nao foi possivel adicionar ao historico");
   }
    }
    
    public void mostrarHistorico() {
    	System.out.println(historicos.toString());    	
    }
   
 
    
    

 
}
