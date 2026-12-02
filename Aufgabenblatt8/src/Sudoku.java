/**
 * Musterlösung für Blatt 4, Aufgabe 1
 * 
 * @author Tobias Lauer
 *
 */
public class Sudoku {

	/**
	 * Sudoku auf der Konsole ausgeben.
	 * 
	 * @param grid das auszugebende Gitter
	 */
	static void showSudoku(int[][] grid) {
		System.out.println("-------------------------");
		// Schleife für die 9 Zeilen
		for (int row = 0; row < 9; row++) {
			System.out.print("| "); // linker Rand + Leerzeichen
			// Schleife für die 9 Spalten (Felder innerhalb jeder Zeile)
			for (int col = 0; col < 9; col++) {
				if (grid[row][col] == 0) { // wenn leer (Wert=0) ...
					System.out.print("."); // ... dann einen Punkt anzeigen anzeigen
				} else {
					System.out.print(grid[row][col]); // sonst Zahlenwert anzeigen
				}
				System.out.print(" "); // danach ein Leerzeichen
				if (col % 3 == 2) { // nach jeweils 3 Spalten ...
					System.out.print("| "); // ... ein senkrechter Trennstrich
				}
			}
			System.out.println(); // Zeilenumbruch am Ende der Zeile
			if (row % 3 == 2) { // nach jeweils 3 Zeilen ein waagrechter Trennstrich
				System.out.println("-------------------------");
			}
		}
	}

	/**
	 * Fügt im Sudoku in der übergebenen Zeile und Spalte die übergebene Zahl ein.
	 * 
	 * @param row die Zeile
	 * @param col die Spalte
	 * @param num die einzutragende Zahl
	 */
	static void insert(int[][] grid, int row, int col, int num) {
		// Alle Bedingungen überprüfen
		if (row >= 0 && row < 9 && col >= 0 && col < 9 && num >= 1 && num <= 9) {
			grid[row][col] = num; // wenn erfüllt, dann eintragen
		}
	}

	/**
	 * Prüft, ob im übergebenen Grid an der übergebenen Position ein Zeilenkonflikt
	 * vorliegt.
	 * 
	 * @param grid das Sudoku-Gitter
	 * @param row  die Zeile der gegebenen Position
	 * @param col  die Spalte der gegebenen Position
	 * @return true, wenn in der Zeile derselbe Wert nochmals vorkommt
	 */
	static boolean conflictInRow(int[][] grid, int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = grid[row][col];
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe Zeile
			for (int i = 0; i < 9; i++) {
				// Wenn Koordinaten verschieden, aber Zahl gleich ...
				if (i != col && grid[row][i] == zahl) {
					// .. gib true (=Konflikt) zurück
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Prüft, ob im übergebenen Grid an der übergebenen Position ein Spaltenkonflikt
	 * vorliegt.
	 * 
	 * @param grid das Sudoku-Gitter
	 * @param row  die Zeile der gegebenen Position
	 * @param col  die Spalte der gegebenen Position
	 * @return true, wenn in der Spalte derselbe Wert nochmals vorkommt
	 */
	static boolean conflictInColumn(int[][] grid, int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = grid[row][col];
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe Spalte
			for (int i = 0; i < 9; i++) {
				// Wenn Koordinaten verschieden, aber Zahl gleich ...
				if (i != row && grid[i][col] == zahl) {
					// ... gib true (=Konflikt) zurück
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Prüft, ob im übergebenen Grid an der übergebenen Position ein Konflikt im
	 * 3x3-Quadrat vorliegt.
	 * 
	 * @param grid das Sudoku-Gitter
	 * @param row  die Zeile der gegebenen Position
	 * @param col  die Spalte der gegebenen Position
	 * @return true, wenn im 3x3-Quadrat derselbe Wert nochmals vorkommt
	 */
	static boolean conflictInSquare(int[][] grid, int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = grid[row][col];
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe 3x3 Quadrat
			int topmost = (row / 3) * 3; // oberste Zeile des Quadrats
			int leftmost = (col / 3) * 3; // linkeste Spalte des Quadrats
			// Gehe durch das Quadrat
			for (int r = topmost; r < topmost + 3; r++) {
				for (int c = leftmost; c < leftmost + 3; c++) {
					// Wenn Koordinaten verschieden, aber Zahl gleich ...
					if ((c != col || r != row) && grid[r][c] == zahl) {
						// ... gib true (=Konflikt) zurück
						return true;
					}
				}
			}
		}
		return false;
	}

	/**
	 * Prüft, ob im übergebenen Grid an der übergebenen Position ein Sudoku-Konflikt
	 * besteht. Ein Konflikt besthet, falls die Zahl an der Position in derselben
	 * Zeile, Spalte oder demselben 3x3-Quadrat nochmals vorkommt.
	 * 
	 * @param grid das Sudoku-Gitter
	 * @param row  die Zeile der gegebenen Position
	 * @param col  die Spalte der gegebenen Position
	 * @return true, falls ein Konflikt besteht
	 */
	static boolean isConflict(int[][] grid, int row, int col) {
		// Prüfe, ob mind. einer der Konflikte besteht
		return conflictInRow(grid, row, col) || conflictInColumn(grid, row, col) || conflictInSquare(grid, row, col);
	}

	/**
	 * Prüft, ob eine Zahl ohne Konflikt eingetragen werden kann. Falls ein Konflikt
	 * besteht, wird die Zahl nicht eingetragen und es wird false zurückgegegeben.
	 * Andernfalls bleibt die Zahl eingetragen und true wird zurückgegeben.
	 * 
	 * @param grid das Sudoku-Gitter
	 * @param row  die Zeile der gegebenen Position
	 * @param col  die Spalte der gegebenen Position
	 * @param zahl die Zahl, die eingetragen werden soll
	 * @return true, falls Eintragung erfolgreich, ansonsten false.
	 */
	static boolean tryNumber(int[][] grid, int row, int col, int zahl) {
		insert(grid, row, col, zahl);
		if (isConflict(grid, row, col)) {
			// Lösche Zahl wieder, falls Konflikt
			grid[row][col] = 0;
			return false;
		} else {

			return true;
		}
	}

	/**
	 * main-Methode
	 */
	public static void main(String[] args) {
		int[][] grid = new int[9][9]; // 2-dimensionales Array (9x9)

		// Leeres Sudoku anzeigen
		showSudoku(grid);

		// Versuche, das Sudoku zu füllen:
		// Gehe durch alle Zeilen
		for (int row = 0; row < 9; row++) {
			// Gehe durch alle Spalten
			for (int col = 0; col < 9; col++) {
				// Probiere, im aktuellen Feld eine Zahl einzutragen
				int zahl = 0; // Initialisiert mit 0, damit unten alles korrekt beginnt
				boolean success;

				// Mache Eintragungsversuche, solange Eintrag nicht
				// erfolgreich und Zahl <= 9 ist.
				do {
					zahl++;
					success = tryNumber(grid, row, col, zahl);
				} while (!success && zahl <= 9);

				// An dieser Stelle ist entweder die kleinstmögliche Zahl
				// eingetragen oder das Feld blieb leer.
			}
		}

		// Sudoku erneut anzeigen
		showSudoku(grid);
	}

}