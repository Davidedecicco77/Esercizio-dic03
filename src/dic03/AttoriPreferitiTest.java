package dic03;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		
		mieiAttori.attoriPreferiti.add("Alvaro Morte");
		mieiAttori.attoriPreferiti.add("Cillian Murphy");
		mieiAttori.attoriPreferiti.add("Nicolas Cage");
		mieiAttori.attoriPreferiti.add("Will Smith");
		
		mieiAttori.stampaLista();
		
		String attoreSpostato = mieiAttori.attoriPreferiti.remove(0);
		mieiAttori.attoriPreferiti.add(2, attoreSpostato);
		
		System.out.println("--------------------------");
		
		mieiAttori.stampaLista();		

	}

}
