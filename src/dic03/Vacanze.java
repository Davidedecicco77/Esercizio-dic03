package dic03;

public class Vacanze {
	public int [] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int [] { 10, 15, 15, 15, 20, 20, 25, 25, 25, 25, 25};
				
	}
	
	public void mostraGiorniVacanze() {
		
		System.out.println("Anni di servizio: " + anniDiServizio + " -> Giorni di ferie: " + giorniVacanze[anniDiServizio]);
	}
}
