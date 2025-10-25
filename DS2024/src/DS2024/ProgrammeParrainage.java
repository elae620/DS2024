package DS2024;

public class ProgrammeParrainage {

	
		 public static void main(String[] args) {
		 // Création des parrains
		 Parrain[] parrains = new Parrain[10];
		 parrains[0] = new Parrain("Ali", "Ben Ali", 40);
		 parrains[1] = new Parrain("Salah", "Ben Salah", 35);
		 parrains[2] = new ParrainMensuel("Tounes", "Ben Tounes", 45, 100.0);
		
		 // Création des enfants
		 Enfant[] enfants = new Enfant[1025];
		 enfants[0] = new Enfant("Farah", "ben Farah", 10," quatrième année");
		 enfants[1] = new Enfant("Amel", "ben Amel", 12, "Sixième année");
		 enfants[2] = new Enfant("Fedy","Ben Fedy", 11,"Sixième année");
		 enfants[3] = new Enfant("Sarra", "Ben Sarra", 9, "Troisième année");
		 parrains[0].ajouterEnfant(enfants[0]);
		 parrains[2].ajouterEnfant(enfants[1]);
		 parrains[2].ajouterEnfant(enfants[2]);
		 
		 
	        System.out.println("\nNombre total d'enfants parrainés :");
	        
	        int total = 0;
	        for (Parrain p : parrains) {
	            if (p != null) total += p.getNombreEnfantsParraines();
	        }
	        System.out.println("Total = " + total);
	        
	        
	        
			 
		        System.out.println("\nEnfants parrainés en 'Sixième année' :");    
		        for (Parrain p : parrains) {
		            if (p != null) {
		                for (int j = 0; j < p.getNombreEnfantsParraines(); j++) {
		                    Enfant e = p.getMesEnfants()[j];
		                    if (e != null && e.getClasse().trim().equalsIgnoreCase("Sixième année")) {
		                        e.afficherInfos();
		                    }
		                }
		            }
		        }
		        
		        
		        
	        double totalVirements = 0;
	        for (Parrain p : parrains) {
	            if (p instanceof ParrainMensuel) {
	                totalVirements += ((ParrainMensuel) p).calculerVirementTotal();
	            }
	        }
	        System.out.println("\nMontant total des virements : " + totalVirements + " DT\n");

	
	        for (Parrain p : parrains) {
	            if (p != null) {
	                p.afficherInfos();
	                System.out.println("----------------------");
	            }
}
		 }}