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
	double berechnePreis() {
		
		if (aufgebacken) {
			this.grundpreis += 0.30;
			return this.grundpreis;
		}
		return this.grundpreis;
	}
	
	@Override
	String zubereiten() {
		return "Backware "+this.name+" wird im Ofen aufgebacken.";
	}
}
