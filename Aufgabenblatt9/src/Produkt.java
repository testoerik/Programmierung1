/**
 * @author: Erik Hagmüller
 */
public abstract class Produkt {
	protected String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getGrundpreis() {
		return grundpreis;
	}

	public void setGrundpreis(double grundpreis) {
		this.grundpreis = grundpreis;
	}

	protected double grundpreis;

	/** constructor. */
	public Produkt(String name, double grundpreis) {
		this.name = name;
		this.grundpreis = grundpreis;
	}

	public void druckeInfo() {
		System.out.printf("[Name=" + this.name + ", Gesamtpreis=%.2f]\n", berechnePreis());
	}

	/** two abstract methods */
	//
	public abstract double berechnePreis();

	public abstract void zubereiten();
}
