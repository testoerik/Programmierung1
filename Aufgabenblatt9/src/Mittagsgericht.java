/**
 * @author: Erik Hagmüller
 */
public class Mittagsgericht extends Produkt {
	// additional property.
	private boolean vegetarisch;
	
	public Mittagsgericht(String name, double grundpreis, boolean vegetarisch) {
		super(name, grundpreis);
		this.vegetarisch = vegetarisch;
	}
	
	@Override
	public String zubereiten() {
		return "Mittagsgericht "+this.name+" wird in der Küche warm angerichtet.";
	}
	
	@Override
	public double berechnePreis() {
		if (this.vegetarisch) {
			this.grundpreis *= 0.1;
		}
		return this.grundpreis;
	}
}
