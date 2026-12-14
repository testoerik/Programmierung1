/**
 * @author: Erik Hagmüller
 */
public class Backware extends Produkt {
	/**
	 * additional property aufgebacken.
	 */
	private boolean aufgebacken;

	public Backware(String name, double grundpreis, boolean aufgebacken) {
		// call the constructor in Produkt.
		super(name, grundpreis);
		this.aufgebacken = aufgebacken;
	}

	@Override
	public double berechnePreis() {

		if (aufgebacken) {
			return this.grundpreis + 0.30;
		}
		return this.grundpreis;
	}

	@Override
	public void zubereiten() {
		if (this.aufgebacken) {
			System.out.println("Backware " + this.name + " wird im Ofen aufgebacken.");
		} else {
			System.out.println("Backware " + this.name + " wird direkt aus der Auslage genommen.");
		}
	}
}
