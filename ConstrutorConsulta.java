package Metodo_construtor;

public class ConstrutorConsulta {

	public static void main(String[] args) {

		Consulta paciente1 = new Consulta("Vitor", "Dr.Julio " , "18 setembro 2025");
		Consulta paciente2 = new Consulta("Dra.Julia", "Wellington");
		Consulta paciente3 = new Consulta("25 de outubro 2025");
		
		System.out.println("Nome: " + paciente1.getNomePaciente() + "/ Dia: " + paciente1.getData() + "/ Nome Doutor: " + paciente1.getNomeDentista() );
		System.out.println("------------------");
		System.out.println("Nome: " + paciente2.getNomePaciente() +  "/ Nome Doutor: " + paciente2.getNomeDentista());
		System.out.println("------------------");
		System.out.println("Dia: " + paciente3.getData());
		


	}

}
