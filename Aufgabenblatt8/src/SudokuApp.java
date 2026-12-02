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
		sudokuGame1.setStartValue(5, 6, 6);
		sudokuGame1.showSudoku();
		System.out.println(sudokuGame1.getNumberOfStartValues());
		sudokuGame1.setStartValue(8, 8, 8);
		sudokuGame1.showSudoku();
		sudokuGame1.setStartValue(0, 0, 1);
		sudokuGame1.showSudoku();

		/**
		 * fill the smallest possible number in every field.
		 */
		for (int row = 0; row < 9; row++) {

			for (int col = 0; col < 9; col++) {

				for (int num = 1; num < 10; num++) {

					if (sudokuGame1.tryNumber(row, col, num)) {
						sudokuGame1.insert(row, col, num);
						break;

					}
				}
			}
		}
		sudokuGame1.showSudoku();

	}
}