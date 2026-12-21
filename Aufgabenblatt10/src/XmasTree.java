/**
 * Zeichnet einen Tannenbaum gegebener Groesse ohne die Verwendung von
 * Schleifen, sondern mittels Rekursion.
 * 
 * @author Erik Hagnueller
 */
public class XmasTree {

	// Globale Variable f�r die Groesse des Tannenbaums
	private static int size;

	public static void main(String[] args) {
		size = In.readInt("Wie gro� soll Ihr Tannenbaum sein? ");
		System.out.println("Frohe Weihnachten!\n");

		// Ausgabe mit Schleifen
		System.out.println(treeWithLoops(size));

		// Ausgabe mit Rekursion
		// (1) Baumkrone ausgeben
		System.out.println(treeTop(size));

		System.out.println(indent(3));

		System.out.println(bottomRow(4));

		// (2) TODO: Teil (d): Baumstamm ausgeben

	}

	/**
	 * Erzeugt einen Baum mithilfe von Schleifen (ohne Rekursion, zum "Aufw�rmen").
	 * 
	 * @param n Gr��e des Baums
	 * @return der Baum als String
	 */
	private static String treeWithLoops(int n) {
		String tree = "";
		for (int leaves = 1, indentation = n - 1; leaves <= n; leaves++, indentation--) {

			for (int i = 0; i < indentation; i++) {
				tree += ' ';
			}
			for (int leftLeave = 0; leftLeave < leaves; leftLeave++) {
				tree += '/';
			}
			for (int rightLeave = 0; rightLeave < leaves; rightLeave++) {
				tree += '\\';
			}
			tree += '\n';
		}
		for (int trunk = n - 1; trunk > 0; trunk--) {
			tree += ' ';
		}
		tree += "||";
		return tree;
	}

	/**
	 * Erzeugt rekursiv einen String aus n Leerzeichen.
	 * 
	 * @param n die L�nge des Strings
	 * @return String aus n Leerzeichen
	 */
	private static String indent(int n) {
		String s = "";

		// base case
		if (n < 1) {
			return " ";
		} else {
			s += " " + indent(n - 1);
		}

		return s;
	}

	/**
	 * Erzeugt rekursiv die unterste Zeile der Krone eines Weihnachtsbaums der Gr��e
	 * n. Der String besteht aus n-mal '/' gefolgt von n-mal '\'.
	 * 
	 * @param n die Eingabel�nge
	 * @return String wie oben beschrieben
	 */
	private static String bottomRow(int n) {
		String s = "";
		// nicht mehr weitergekommen
		// base case
		if (n == 4) {
			s += "\\";
		} else {
			s += "/" + bottomRow((2 * n) - 1);
		}

		return s;
	}

	/**
	 * Erzeugt rekursiv die Baumkrone eines Weihnachtsbaums der Gr��e n.
	 * 
	 * @param n die Gr��e des Baums
	 * @return Baumkrone als String
	 */
	private static String treeTop(int n) {
		String s = "";

		// TODO: Teil (c)

		return s;
	}

}
