package esdic01;
import com.generation.library.Console;

public class ClockWithConsole {

	public static void main(String[] args) {
		
		// D: dichiarazione variabili 
		int ore; // variabile di input per le ore
		int minuti; // variabile di input per i minuti
		String message = null; // variabile di output
		
		
		// I: input
		Console.print("Inserisci l'ora (0-23)"); // chiedo all'utente di immettere l'ora attuale
		ore = Console.readInt(); // uso il metodo readDouble di Console per leggere un double e lo salvo nella variabile ora, quindi il valore della variabile "ora" adesso dipende dall'utente
		Console.print("Inserisci i minuti (0-59)"); // chiedo all'utente di immettere i minuti attuali
		minuti = Console.readInt(); // uso il metodo readDouble di Console per leggere un double e lo salvo nella variabile ora, quindi il valore della variabile "ora" adesso dipende dall'utente
		
		
		// C: calcolo
		if (ore < 0 || ore > 23 || minuti < 0 || minuti > 59) {
			message = "Orario non valido"; // se l'utente immette uno dei valori citati in una di queste condizioni, la console restituirà "Orario non valido"
		} else if (ore >= 6 && ore < 12) {
			message = "In questo momento è mattina"; // se l'utente immette un valore >= 6 && < 12.00, la console restituirà "mattina"
		} else if (ore >= 12 && ore < 18) {
			message = "In questo momento è pomeriggio"; // se l'utente immette un valore >= 12 && < 18.00, la console restituirà "pomeriggio"
		} else if (ore >= 18 && ore < 23) {
			message = "In questo momento è sera"; // se l'utente immette un valore >= 18.00 && < 23.00, la console restituirà "sera"
		} else {
			message = "In questo momento è notte"; // se l'utente immette un valore diverso da quelli previsti in tutte le condizioni precedenti, la console restituirà "notte"
		}

		
		// O: output
		Console.print(message);
	}

}
