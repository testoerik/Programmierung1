/**
 * @author: Erik Hagmüller
 */
public class Bestellung extends Produkt {
	// additional property.
	Produkt[] order;
	
	// constructor
	public Bestellung(String name, double grundpreis) {
		super(name, grundpreis);
	}
	
	public void produktHinzufügen(Produkt p) {
		this.order = p;
	}
}
