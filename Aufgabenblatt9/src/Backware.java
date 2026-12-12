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
		double grundPreis = getGrundpreis();
		if (aufgebacken) {
			grundPreis += 0.30;
			return grundPreis;
		}
		return grundPreis;
	}
	
	@Override
	String zubereiten() {
		String name = getName();
		return "Backware "+name+" wird im Ofen aufgebacken.";
	}
}
