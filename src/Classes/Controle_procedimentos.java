package Classes;

import java.util.ArrayList;

public class Controle_procedimentos {

    private ArrayList<String> vacinas;
    private ArrayList<String> Banhos;
    private ArrayList<String> Exames;

    public Controle_procedimentos() {
        vacinas = new ArrayList<String>();
        Banhos = new ArrayList<String>();
        Exames = new ArrayList<String>();
    }

    public Controle_procedimentos(String vacinas, String banhos, String exames) {
        this();

        adicionarVacina(vacinas);
        adicionarBanho(banhos);
        adicionarExame(exames);
    }

    public ArrayList<String> getVacinas() {
        return new ArrayList<String>(vacinas);
    }

    public void setVacinas(String vacina) {
        adicionarVacina(vacina);
    }

    public ArrayList<String> getBanhos() {
        return new ArrayList<String>(Banhos);
    }

    public void setBanhos(String banho) {
        adicionarBanho(banho);
    }

    public ArrayList<String> getExames() {
        return new ArrayList<String>(Exames);
    }

    public void setExames(String exame) {
        adicionarExame(exame);
    }

    public void adicionarVacina(String vacina) {
        if (vacina != null && !vacina.trim().isEmpty()) {
            vacinas.add(vacina);
        }
    }

    public void adicionarBanho(String banho) {
        if (banho != null && !banho.trim().isEmpty()) {
            Banhos.add(banho);
        }
    }

    public void adicionarExame(String exame) {
        if (exame != null && !exame.trim().isEmpty()) {
            Exames.add(exame);
        }
    }

    public void mostrarProcedimentos() {

        System.out.println("VACINAS:");
        for (String vacina : vacinas) {
            System.out.println(vacina);
        }

        System.out.println("BANHOS:");
        for (String banho : Banhos) {
            System.out.println(banho);
        }

        System.out.println("EXAMES:");
        for (String exame : Exames) {
            System.out.println(exame);
        }
    }
}
