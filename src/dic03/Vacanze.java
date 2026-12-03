package dic03;

public class Vacanze {
	public int [] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int [] { 10, 15, 20, 25};
	}
	
	public void mostraGiorniVacanze() {
		if (anniDiServizio < 0) {
			System.out.println("Errore: anni di servizio non validi!");
			return;
		}
		
		int indice = Math.min(3, (anniDiServizio + 2) / 3 + anniDiServizio / 6);
		
		System.out.println("Anni di servizio: " + anniDiServizio + " -> Giorni di ferie: " + giorniVacanze[indice]);
	}
}
