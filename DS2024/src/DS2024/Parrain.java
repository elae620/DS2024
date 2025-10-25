package DS2024;

public class Parrain extends Personne {
	protected int idParrain;
	public static  int compt=0;
	protected int nombreEnfantsParraines;
	protected int MAX=100;
	protected Enfant[] mesEnfants;
	
	

	public Parrain(String nom,String prenom,int age) {
		super(nom,prenom,age);
		compt++;
		idParrain=compt;
		this.nombreEnfantsParraines = 0;
		mesEnfants=new Enfant[MAX];
	}
	
	void ajouterEnfant(Enfant enfant) {
		if (this.getNombreEnfantsParraines()<MAX) {
			mesEnfants[nombreEnfantsParraines]=enfant;
			nombreEnfantsParraines++;
			System.out.print("\nEnfant ajoutee!");
		}else {
			System.out.print("\nLe parrain est au complet!");
		}
	}
	
	public void afficherInfos() {
		System.out.print("id Parrain: "+this.idParrain+" nombre des enfants parrains: "+this.nombreEnfantsParraines+"\n Infos sur les enfants: \n");
		for (int i=0;i<nombreEnfantsParraines;i++) {
            if (mesEnfants[i] != null) {
                mesEnfants[i].afficherInfos();
            }
		}
		
	}

	public int getNombreEnfantsParraines() {
		return nombreEnfantsParraines;
	}


	public int getIdParrain() {
		return idParrain;
	}

	public static int getCompt() {
		return compt;
	}
    public Enfant[] getMesEnfants() {
        return mesEnfants;
    }
	

}
