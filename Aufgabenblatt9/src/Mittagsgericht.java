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
	public void zubereiten() {
		System.out.println("Mittagsgericht "+this.name+" wird in der Küche warm angerichtet.");
	}
	
	@Override
	public double berechnePreis() {
		if (this.vegetarisch) {
			return (this.grundpreis) - (this.grundpreis * 0.1);
		}
		return this.grundpreis;
	}
}
