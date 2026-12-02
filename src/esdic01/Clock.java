package esdic01;


public class Clock {
	
	// D: dichiarazione variabili 
	public int ore; // variabile di input per le ore
	public int minuti; // variabile di input per i minuti
	public String message = null; // variabile di output
	
	
	// C: calcolo
	public void displayPartOfDay() {
		
		if (ore < 0 || ore > 23 || minuti < 0 || minuti > 59) {
			message = "Orario non valido"; // se ore ha uno dei valori citati in una di queste condizioni, la console restituirà "Orario non valido"
		} else if (ore >= 6 && ore < 12) {
			message = "In questo momento è mattina"; // se ore >= 6 && < 12.00, la console restituirà "mattina"
		} else if (ore >= 12 && ore < 18) {
			message = "In questo momento è pomeriggio"; // se ore >= 12 && < 18.00, la console restituirà "pomeriggio"
		} else if (ore >= 18 && ore < 23) {
			message = "In questo momento è sera"; // se ore >= 18.00 && < 23.00, la console restituirà "sera"
		} else {
			message = "In questo momento è notte"; // se ore ha un valore diverso da quelli previsti in tutte le condizioni precedenti, la console restituirà "notte"
		}
		
		
	// O: output
		System.out.println(message);
	}
	
}
