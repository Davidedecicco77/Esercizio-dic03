package dic03;

public class VacanzeTest {

	public static void main(String[] args) {
		Vacanze mieVacanze = new Vacanze();
		mieVacanze.setVacanze();
		mieVacanze.anniDiServizio = 6;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio =3;
		mieVacanze.mostraGiorniVacanze();
		mieVacanze.anniDiServizio = 4;
		mieVacanze.mostraGiorniVacanze();

	}
}
