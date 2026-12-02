package esdic01;
import com.generation.library.Console;

public class DataWithConsole {

	public static void main(String[] args) {
		
		// D: dichiarazione variabili
		int giorno;
		
		
		// I: input
		Console.print("Inserisci il numero del giorno della settimana"); // chiedo all'utente di immettere il giorno della settimana con un numero da 1 a 7
		giorno = Console.readInt(); // uso il metodo readInt di Console per leggere un intero e lo salvo nella variabile giorno
		
		
		// C: calcolo e O: output
		switch(giorno) {
		case 1:
			Console.print("Lunedì"); // se l'utente immette 1, la console restituirà "Lunedì"
			break; // esco dallo switch
		case 2:
			Console.print("Martedì"); // se l'utente immette 2, la console restituirà "Martedì"
			break;
		case 3:
			Console.print("Mercoledì"); // se l'utente immette 3, la console restituirà "Mercoledì"
			break; // esco dallo switch
		case 4:
			Console.print("Giovedì"); // se l'utente immette 4, la console restituirà "Giovedì"
			break; // esco dallo switch
		case 5:
			Console.print("Venerdì"); // se l'utente immette 5, la console restituirà "Venerdì"
			break; // esco dallo switch
		case 6:
			Console.print("Sabato"); // se l'utente immette 6, la console restituirà "Sabato"
			break; // esco dallo switch
		case 7:
			Console.print("Lunedì"); // se l'utente immette 7, la console restituirà "Domenica"
			break; // esco dallo switch
		default:
			Console.print("Errore / Numero immesso non valido"); // se l'utente immette un valore diverso da quelli previsti nei vari case, la console restituirà un messaggio di errore
		}
		
	}
	
}
