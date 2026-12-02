package esdic01;

public class Data {
	
	// D: dichiarazione variabili
	public int giorno;
	
	
	// C: calcolo e O: output
	public void mostraGiorno() {
		switch(giorno) {
		case 1:
			 System.out.println("Lunedì"); // se giorno == 1, la console restituirà Lunedì
			break; // esco dallo switch
		case 2:
			 System.out.println("Martedì"); // se giorno == 2, la console restituirà Martedì
			break;
		case 3:
			 System.out.println("Mercoledì"); // se giorno == 3, la console restituirà Mercoledì
			break; // esco dallo switch
		case 4:
			 System.out.println("Giovedì"); // se giorno == 4, la console restituirà Giovedì
			break; // esco dallo switch
		case 5:
			 System.out.println("Venerdì"); // se giorno == 5, la console restituirà Venerdì
			break; // esco dallo switch
		case 6:
			 System.out.println("Sabato"); // se giorno == 6, la console restituirà Sabato
			break; // esco dallo switch
		case 7:
			 System.out.println("Lunedì"); // se giorno == 7, la console restituirà Domenica
			break; // esco dallo switch
		default:
			 System.out.println("Errore / Numero immesso non valido"); // se giorno ha un valore diverso da quelli previsti nei vari case, la console restituirà un messaggio di errore
		}
		
	}

}
