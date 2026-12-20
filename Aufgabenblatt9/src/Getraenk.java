/*
 * @auhtor: Erik Hagmüller
 */
public class Getraenk extends Produkt {
	// additional property
	private Groesse groesse;

	public Getraenk(String name, double grundpreis, Groesse groesse) {
		super(name, grundpreis);
		this.groesse = groesse;
	}

	@Override
	public void zubereiten() {
		System.out.println("Getränk " + this.name + " (" + this.groesse + ") wird frisch gezapft/aufgebrüht.");
	}

	@Override
	public double berechnePreis() {

		switch (this.groesse) {
		case Mittel:
			return this.grundpreis + 0.50;
		case Gross:
			return this.grundpreis + 1.0;
		default:
			break;
		}
		return this.grundpreis;
	}
}
