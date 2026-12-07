/**
 * @author: Erik Hagmüller
 * the class SudokuGame contains the entire logic of a sudoku game.
 * e.g. are only numbers between 1 and 9 in a 3x3 grid ? Are there any number conflicts in a row or in a column (same numbers in a row / column) ?
 * in this class we don't have to worry, if the number is bigger than 10 or less than 0. Our sudokuField class handles it already.
 */
public class SudokuGame {
	/**
	 * private attribute which tells the complexity of the Sudoku. The smaller
	 * startValues, the more complex the Sudoku game.
	 */
	private int numberOfStartValues;

	/**
	 * private attribute which is a two-dimensional array (9x9).
	 */
	private SudokuField[][] grid;

	/**
	 * Sudoku auf der Konsole ausgeben.
	 * 
	 * @param grid das auszugebende Gitter
	 */

	/**
	 * default-constructor.
	 * 
	 */
	public SudokuGame() {
		/**
		 * initialize startValues.
		 * 
		 */
		this.numberOfStartValues = 0;
		/**
		 * initialize the Sudoku-grid. in order to do that, we have to initialize a 2
		 * dimensional Array. Next, we have to fill the array with Sudoku-field objects.
		 */
		this.grid = new SudokuField[9][9];
		for (int i = 0; i < 9; i++) {

			for (int j = 0; j < 9; j++) {

				this.grid[j][i] = new SudokuField();
			}
		}
	}

	public void showSudoku() {
		System.out.println("-------------------------");
		// Schleife für die 9 Zeilen
		for (int row = 0; row < 9; row++) {
			System.out.print("| "); // linker Rand + Leerzeichen
			// Schleife für die 9 Spalten (Felder innerhalb jeder Zeile)
			for (int col = 0; col < 9; col++) {
				if (this.grid[row][col].getValue() == 0) { // wenn leer (Wert=0) ...
					System.out.print("."); // ... dann einen Punkt anzeigen anzeigen
				} else {
					System.out.print(this.grid[row][col].getValue()); // sonst Zahlenwert anzeigen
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

	/*
	 * getter method for the start values.
	 */
	public int getNumberOfStartValues() {
		return this.numberOfStartValues;

	}

	/**
	 * setter method which sets startValue
	 */
	public void setStartValue(int row, int col, int number) {
		/** the start value should be fixed, so we need to call this constructor. */
		if ((row >= 0 && row < 9) && (col >= 0 && col < 9) && !this.grid[row][col].isFixed()) {
		this.grid[row][col] = new SudokuField(number);
		/**
		 * before we increment numberOfStartValues we need to check if the number was
		 * successfully registered in the Sudoku grid. Therefore we need to check if the
		 * registered number at the given position is fixed.
		 */
		}
		if (this.grid[row][col].isFixed()) {
			numberOfStartValues++;
		}
	}

	/**
	 * Fügt im Sudoku in der übergebenen Zeile und Spalte die übergebene Zahl ein.
	 * 
	 * @param row die Zeile
	 * @param col die Spalte
	 * @param num die einzutragende Zahl
	 */
	public void insert(int row, int col, int num) {
		// Alle Bedingungen überprüfen
		if (row >= 0 && row < 9 && col >= 0 && col < 9) {
			this.grid[row][col].setValue(num);
		}
	}

	/**
	 * Prüft, ob im übergebenen Grid an der übergebenen Position ein Zeilenkonflikt
	 * vorliegt.
	 * 
	 * @param row die Zeile der gegebenen Position
	 * @param col die Spalte der gegebenen Position
	 * @return true, wenn in der Zeile derselbe Wert nochmals vorkommt
	 */
	private boolean conflictInRow(int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = this.grid[row][col].getValue();
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe Zeile
			for (int i = 0; i < 9; i++) {
				// Wenn Koordinaten verschieden, aber Zahl gleich ...
				if (i != col && this.grid[row][i].getValue() == zahl) {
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
	 * @param row die Zeile der gegebenen Position
	 * @param col die Spalte der gegebenen Position
	 * @return true, wenn in der Spalte derselbe Wert nochmals vorkommt
	 */
	private boolean conflictInColumn(int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = this.grid[row][col].getValue();
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe Spalte
			for (int i = 0; i < 9; i++) {
				// Wenn Koordinaten verschieden, aber Zahl gleich ...
				if (i != row && this.grid[i][col].getValue() == zahl) {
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
	private boolean conflictInSquare(int row, int col) {
		// Lies die Zahl an der gegeben Position
		int zahl = this.grid[row][col].getValue();
		if (zahl > 0) { // Feld muss ausgefüllt sein
			// Prüfe 3x3 Quadrat
			int topmost = (row / 3) * 3; // oberste Zeile des Quadrats
			int leftmost = (col / 3) * 3; // linkeste Spalte des Quadrats
			// Gehe durch das Quadrat
			for (int r = topmost; r < topmost + 3; r++) {
				for (int c = leftmost; c < leftmost + 3; c++) {
					// Wenn Koordinaten verschieden, aber Zahl gleich ...
					if ((c != col || r != row) && this.grid[r][c].getValue() == zahl) {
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
	private boolean anyConflict(int row, int col) {
		// Prüfe, ob mind. einer der Konflikte besteht
		return conflictInRow(row, col) || conflictInColumn(row, col) || conflictInSquare(row, col);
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
	public boolean tryNumber(int row, int col, int zahl) {
		/** we have to make sure that the field has not a fixed value. */
		if (((row >= 0 && row < 9) && (col >= 0 && col < 9) && (zahl > 0 && zahl <= 9)) && !(this.grid[row][col].isFixed())) {
			insert(row, col, zahl);
			if (anyConflict(row, col)) {
				this.grid[row][col] = new SudokuField();
				return false;
			} else {
				return true;
			}
		} else {
			return false;
		}
	}
}
