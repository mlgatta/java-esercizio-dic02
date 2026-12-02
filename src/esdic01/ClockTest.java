package esdic01;

public class ClockTest {

	public static void main(String[] args) {
		
		Clock myClock = new Clock(); // dichiaro e creo un oggetto di tipo orologio
		
		myClock.ore = 23; // assegno il valore alla variabile ore 
		myClock.minuti = 30; // assegno il valore alla variabile minuti
		
		myClock.displayPartOfDay(); // stampo l'output rispettivo del valore dato alla variabile
	}

}
