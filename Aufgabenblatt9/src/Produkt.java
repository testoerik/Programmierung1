/**
 * @author: Erik Hagmüller
 */
public abstract class Produkt {
	private String name;
	private double grundpreis;
	
	public String getName() {
		return name;
	}

	public double getGrundpreis() {
		return grundpreis;
	}
	
	/**constructor.*/
	public Produkt(String name, double grundpreis) {
		this.name = name;
		this.grundpreis = grundpreis;
	}
	
	public void druckeInfo() {
		System.out.println("[name="+this.name+", grundpreis="+this.grundpreis+']');
	}
	
	/**two abstract methods*/
	//
	abstract double berechnePreis();
	
	abstract String zubereiten();
}
