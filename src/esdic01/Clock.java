package esdic01;


public class Clock {
	
	// D: dichiarazione variabili
	public double ora; // variabile di input
	public String message = null; // variabile di output
	
	
	// C: calcolo
	public void displayPartOfDay() {
		if (ora >= 6.00 && ora < 12.00) {
			message = "In questo momento è mattina"; // se ora >= 6 && < 12.00, la console restituirà "mattina"
		} else if (ora >= 12.00 && ora < 18.00) {
			message = "In questo momento è pomeriggio"; // se ora >= 12 && < 18.00, la console restituirà "pomeriggio"
		} else if (ora >= 18.00 && ora < 23.00) {
			message = "In questo momento è sera"; // se ora >= 18.00 && < 23.00, la console restituirà "sera"
		} else if ((ora >= 23.00 && ora < 24.00) || (ora >= 00.00 && ora < 6.00)) {
			message = "In questo momento è notte"; // se ora >= 23.00 && < 24.00 || >= 00.00 && < 6.00, la console restituirà "notte"
		} else {
			message = "Orario non valido"; // se ora ha un valore diverso da quelli previsti in tutte le condizioni precedenti, la console restituirà "Orario non valido"
		}
		
		
	// O: output
		System.out.println(message);
	}
	
}
