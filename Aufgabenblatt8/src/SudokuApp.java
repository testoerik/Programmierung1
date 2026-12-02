/**
 * @author: Erik Hagmüller
 */
public class SudokuApp {
	public static void main(String[] args) {
		/**
		 * initialize new SudokuGame object.
		 */
		SudokuGame sudokuGame1 = new SudokuGame();
		sudokuGame1.setStartValue(3, 2, 5);
		sudokuGame1.showSudoku();
	}
}
