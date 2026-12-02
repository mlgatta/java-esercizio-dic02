package esdic01;
import com.generation.library.Console;

public class ClockWithConsole {

	public static void main(String[] args) {
		
		// D: dichiarazione variabili
		double ora; // variabile di input
		String message = null; // variabile di output
		
		
		// I: input
		Console.print("Inserisci l'ora corrente (per favore tra ore e minuti inserisci il punto)"); // chiedo all'utente di immettere l'ora attuale
		ora = Console.readDouble(); // uso il metodo readDouble di Console per leggere un double e lo salvo nella variabile ora, quindi il valore della variabile "ora" adesso dipende dall'utente
		
		
		// C: calcolo
		if (ora >= 6.00 && ora < 12.00) {
			message = "In questo momento è mattina"; // se l'utente immette un valore >= 6 && < 12.00, la console restituirà "mattina"
		} else if (ora >= 12.00 && ora < 18.00) {
			message = "In questo momento è pomeriggio"; // se l'utente immette un valore >= 12 && < 18.00, la console restituirà "pomeriggio"
		} else if (ora >= 18.00 && ora < 23.00) {
			message = "In questo momento è sera"; // se l'utente immette un valore >= 18.00 && < 23.00, la console restituirà "sera"
		} else if ((ora >= 23.00 && ora < 24.00) || (ora >= 00.00 && ora < 6.00)) {
			message = "In questo momento è notte"; // se l'utente immette un valore >= 23.00 && < 24.00 || >= 00.00 && < 6.00, la console restituirà "notte"
		} else {
			message = "Orario non valido"; // se l'utente immette un valore diverso da quelli previsti in tutte le condizioni precedenti, la console restituirà "Orario non valido"
		}

		
		// O: output
		Console.print(message);
	}

}
