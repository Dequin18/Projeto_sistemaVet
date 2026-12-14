package Classes;

import java.util.ArrayList;
import java.util.List;

public class Historico {

	private List<RegistroConsulta> historicos;

    public Historico() {
    
        historicos = new ArrayList<RegistroConsulta>();
    }
    
    public void adicionarRegistro(RegistroConsulta RG1) {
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
