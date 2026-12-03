package dic03;

public class VacanzeTest {

	public static void main(String[] args) {
		Vacanze mieVacanze = new Vacanze();
		mieVacanze.setVacanze();
		mieVacanze.anniDiServizio = 0;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio = 1;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio = 7;
		mieVacanze.mostraGiorniVacanze();

	}

}
