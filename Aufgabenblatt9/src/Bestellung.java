/**
 * @author: Erik Hagmüller
 * this class models an order.
 */
public class Bestellung {
	// additional property.
	private Produkt[] order;
	private int indexOrder;

	// constructor.
	public Bestellung() {
		this.indexOrder = 0;
		this.order = new Produkt[20];
	}
	
	public void produktHinzufuegen(Produkt p) {
		if ((this.indexOrder) > (this.order.length - 1)) {
			// do nothing
			return;
		}
		this.order[indexOrder] = p;
		this.indexOrder++;
	}
	
	public double berechneGesamtpreis() {
		double totalPrice = 0;
		
		for (int i = 0; i < this.order.length - 1; i++) {
			totalPrice += this.order[i].grundpreis;
		}
		
		return totalPrice;
	}
	
	public void kassenbonDrucken() {
		
		for (int i = 0; i < this.order.length - 1; i++) {
			System.out.println(this.order[i].zubereiten());
			this.order[i].druckeInfo();
		}
	}
}
