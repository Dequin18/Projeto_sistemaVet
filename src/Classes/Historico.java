package Classes;

import java.util.ArrayList;
import java.util.List;

public class Historico {

    private String Nome_Animal;
    private String Data_Consulta;
    private Registro_consulta RG1;
    private List<Registro_consulta> historicos;

    public Historico(String Nome_Animal, String Data_consulta) {

        this.Nome_Animal = Nome_Animal;
        this.Data_Consulta = Data_consulta;
      
        historicos = new ArrayList<Registro_consulta>();
    }
    
    public void AdicionarRegistro(Registro_consulta RG1) {
   if(historicos != null) {
	   historicos.add(RG1);	
	   System.out.println("Adicionado ao historico");
   } else {
	   System.out.println("Nao foi possivel adicionar ao historico");
   }
    }

 
}
