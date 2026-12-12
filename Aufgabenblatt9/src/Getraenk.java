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
	public String zubereiten() {
		return "Getränk "+this.name+" ("+this.groesse+") wird frisch gezapft/aufgebrüht.";
	}
	
	@Override
	public double berechnePreis() {
		
		switch (this.groesse) {
		case Mittel:
			this.grundpreis += 0.50;
			break;
		case Gross:
			this.grundpreis += 1.0;
			break;
		default:
			break;
		}
		return this.grundpreis;
	} 
}
