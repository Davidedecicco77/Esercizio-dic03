package dic03;

import java.util.ArrayList;

public class AttoriPreferiti {
	
	public ArrayList<String> attoriPreferiti = new ArrayList<String>();
	
	public void stampaLista() {
		
		for(int i = 0; i < attoriPreferiti.size(); i++) {
			System.out.println("* " + attoriPreferiti.get(i));
		}
		
	}
}
