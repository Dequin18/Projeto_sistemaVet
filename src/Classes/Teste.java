package Classes;

public class Teste {

    public static void testarAnimaisETutores() {

        // Criando os tutores
        Tutores t1 = new Tutores("Carlos", 35);
        Tutores t2 = new Tutores("Maria", 28);

        // Criando os animais
        Animal a1 = new Animal("Rex", "Labrador", 5, 28.5, "Cachorro");
        Animal a2 = new Animal("Mimi", "Siames", 3, 4.5, "Gato");

        // Associando animais aos tutores
        t1.adicionarAnimal(a1);
        t1.adicionarAnimal(a2);

        // Testando duplicidade
        t1.adicionarAnimal(a1);

        // Tentando associar Rex a outro tutor
        t2.adicionarAnimal(a1);

        System.out.println("DADOS DO TUTOR:");
        t1.MostrarInformacoes();

        System.out.println("------------------------------");

        System.out.println("DADOS DOS ANIMAIS:");
        a1.mostrarDados();
        System.out.println("------------------------------");
        a2.mostrarDados();

        System.out.println("------------------------------");

        System.out.println("TUTOR DO REX: " + a1.getTutor().getNome());
    }

    public static void testarVeterinarios() {

        // Criando os veterinarios
        Veterinario v1 = new Veterinario("Roberto", 40, "Clinica Geral");
        Veterinario v2 = new Veterinario("Fernanda", 32, "Dermatologia");

        // Criando o animal
        Animal a1 = new Animal("Rex", "Labrador", 5, 28.5, "Cachorro");

        // Associando veterinarios
        a1.adicionarVeterinario(v1);
        a1.adicionarVeterinario(v2);

        // Testando duplicidade
        a1.adicionarVeterinario(v1);

        System.out.println("VETERINARIOS QUE ATENDERAM O REX:");
        a1.mostrarVeterinarios();
    }

    public static void testarAgendamentosEConsultas() {

        // Criando os objetos
        Tutores t1 = new Tutores("Carlos", 35);

        Animal a1 = new Animal("Rex", "Labrador", 5, 28.5, "Cachorro");
        t1.adicionarAnimal(a1);

        Veterinario v1 = new Veterinario("Roberto", 40, "Clinica Geral");

        // Criando o controle de procedimentos
        Controle_procedimentos cp1 = new Controle_procedimentos();

        cp1.adicionarVacina("Vacina antirrabica");
        cp1.adicionarBanho("Banho completo");
        cp1.adicionarExame("Exame de sangue");

        // Criando o agendamento
        Agendamentos ag1 = new Agendamentos(
                "09/12/2026",
                "09:00",
                a1,
                v1,
                t1,
                cp1
        );

        System.out.println("DADOS DO AGENDAMENTO:");
        ag1.mostrarDados();

        System.out.println("------------------------------");

        // Registrando a consulta
        Registro_consulta r1 = new Registro_consulta(
                a1,
                v1,
                cp1,
                "09:00",
                "09/12/2026",
                "Consulta de rotina. Animal saudavel."
        );

        System.out.println("DADOS DA CONSULTA:");
        r1.mostrarDados();

        System.out.println("------------------------------");

        // Criando o historico da consulta
        Historico h1 = new Historico(r1);

        System.out.println("HISTORICO:");
        h1.mostrarDados();
    }

    public static void main(String[] args) {

        testarAnimaisETutores();

        System.out.println("==============================");

        testarVeterinarios();

        System.out.println("==============================");

        testarAgendamentosEConsultas();
    }
}
