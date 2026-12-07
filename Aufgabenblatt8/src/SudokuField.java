/**
 * this class models a single 1x1 sudoku field.
 * it contains all the logic of a single sudoku field.
 * e.g. is the number greater than 0 and less than 10 ? Does a field contains a fixed value ?
 * the user can also set values.
 * 
 * @author Tobias Lauer
 */
public class SudokuField {
	private int value;
	private boolean fixedValue;

	/**
	 * Erstellt ein neues leeres Feld.
	 */
	SudokuField() {
		value = 0;
		fixedValue = false;
	}

	/**
	 * Erzeugt ein neues gefuelltes Feld. Dieses Feld ist "fixed", d.h. der Wert
	 * kann nicht geloescht/überschrieben werden.
	 * 
	 * @param number der eingetragene Wert
	 */
	SudokuField(int number) {
		if (number > 0 && number < 10) {
			this.value = number;
			this.fixedValue = true;
		}
	}

	/**
	 * Gibt den Wert dieses Feldes zurück (0, falls das Feld leer ist).
	 * 
	 * @return der Wert dieses Feldes
	 */
	public int getValue() {
		return value;
	}

	/**
	 * Setzte den Wert dieses Feldes auf den uebergebenen Wert, sofern das Feld
	 * nicht "fixed" ist.
	 * 
	 * @param value der einzutragende Wert
	 */
	public void setValue(int value) {
		if (!fixedValue && value > 0 && value < 10) {
			this.value = value;
		}
	}

	/**
	 * Loescht den Wert dieses Feldes, sofern das Feld kein Startfeld ist ("fixed").
	 */
	public void clear() {
		if (!fixedValue) {
			value = 0;
		}
	}

	/**
	 * Gibt zurueck, ob dieses Feld leer ist.
	 * 
	 * @return true, wenn das Feld leer ist
	 */
	public boolean isEmpty() {
		return value == 0;
	}

	/**
	 * Gibt zurueck, ob dieses Feld ein Startfeld ist ("fixed").
	 * 
	 * @return true, wenn das Feld ein Startfeld ist
	 */
	public boolean isFixed() {
		return fixedValue;
	}

}