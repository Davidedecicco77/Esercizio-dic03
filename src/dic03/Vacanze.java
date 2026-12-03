package dic03;

public class Vacanze {
	public int [] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int [4];
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 20;
		giorniVacanze[3] = 25;
	}
	
	public void mostraGiorniVacanze() {
		
		if(anniDiServizio < 0) {
			System.out.println("Errore: gli anni di servizio inseriti non sono validi!");
			return;
		}
		
		int [] soglie;
		soglie = new int[3];
		soglie[0] = 1;
		soglie[1] = 4;
		soglie[2] = 6;
		
		int indice = 0;
		
		for (int i = 0; i < 3; i++) {
			if (anniDiServizio >= soglie[i]) {
				indice++;
			}
		}
		
		System.out.println("Anni di servizio: " + anniDiServizio + " -> Giorni di ferie spettanti: " + giorniVacanze[indice]);
	}
}
