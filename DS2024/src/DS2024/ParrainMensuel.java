package DS2024;

public class ParrainMensuel extends Parrain{
	private double VirementMensuel;

	public double getVirementMensuel() {
		return VirementMensuel;
	}


	public ParrainMensuel(String nom,String prenom,int age,double virementMensuel) {
		super(nom,prenom,age);
		VirementMensuel=virementMensuel;
		
	}
	
	public double calculerVirementTotal() {
		return(this.nombreEnfantsParraines*this.VirementMensuel);
	}
	
	public void afficherInfos() {
		super.afficherInfos();
		double tot=calculerVirementTotal();
		System.out.print("\nMontant total de virement mensuel: "+tot);
	}
	
	

}
