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
		int indice;
		
		if (anniDiServizio < 0) {
			System.out.println("Errore: anni di servizio non validi!");
			return;
		}
		
		
		if(anniDiServizio < 1) {
			indice = 0;
		} else if (anniDiServizio <= 3) {
			indice = 1;
		} else if (anniDiServizio <= 5) {
			indice = 2;
		} else {
			indice = 3;
		}
		
		System.out.println("Anni di servizio: " + anniDiServizio + " -> Giorni di ferie spettanti: " + giorniVacanze[indice]);
	}
}
