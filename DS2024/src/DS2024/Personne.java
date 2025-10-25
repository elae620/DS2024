package DS2024;

public class Personne {
	protected String Nom;
	protected String Prenom;
	protected int Age;

	public String getNom() {
		return Nom;
	}



	public String getPrenom() {
		return Prenom;
	}


	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		if (age>0) {
			Age=age;
		}else {
			System.out.print("\nl'age doit etre positive!");
		}

	}

	public Personne(String nom, String prenom, int age) {
		Nom=nom;
		Prenom=prenom;
		Age=age;
	}
	
	public void afficherInfos() {
		System.out.print("\nNom: "+this.Nom+" Prenom: "+this.Prenom+" Age: "+this.Age);
	}
	
	

}
