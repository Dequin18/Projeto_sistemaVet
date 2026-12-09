package Classes;

public class Controle_procedimentos {
private String vacinas;
private String Banhos;
private String Exames;
public Controle_procedimentos(String vacinas, String banhos, String exames) {
	super();
	this.vacinas = vacinas;
	Banhos = banhos;
	Exames = exames;
}
public String getVacinas() {
	return vacinas;
}
public void setVacinas(String vacinas) {
	this.vacinas = vacinas;
}
public String getBanhos() {
	return Banhos;
}
public void setBanhos(String banhos) {
	Banhos = banhos;
}
public String getExames() {
	return Exames;
}
public void setExames(String exames) {
	Exames = exames;
}



}
