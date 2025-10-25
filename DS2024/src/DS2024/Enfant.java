package DS2024;

public class Enfant extends Personne {
	public static int cmpt=0;
	private int IdEnfant;
	private String Classe;
	

	public Enfant(String nom, String prenom, int age) {
		  super(nom,prenom,age);
	}
	
	public Enfant(String nom, String prenom, int age,String classe) {
		  super(nom,prenom,age);
		  cmpt++;
		  IdEnfant=cmpt;
		  Classe=classe;
	}
	
	public void afficherInfos() {
		System.out.print("\nNom: "+this.Nom+" Prenom: "+this.Prenom+" Age: "+this.Age+" id de l'enfant: "+this.IdEnfant+" Classe: "+this.Classe);
	}

	public int getIdEnfant() {
		return IdEnfant;
	}

	public String getClasse() {
		return Classe;
	}
	
	
	

}
