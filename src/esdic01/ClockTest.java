package esdic01;

public class ClockTest {

	public static void main(String[] args) {
		
		Clock myClock = new Clock(); // dichiaro e creo un oggetto di tipo orologio
		
		myClock.ora = 23.30; // assegno il valore alla variabile ora
		
		myClock.displayPartOfDay(); // stampo l'output rispettivo del valore dato alla variabile
	}

}
