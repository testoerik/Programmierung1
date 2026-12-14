/**
 * @author: Erik Hagmüller
 */
public class CafeTest {

	public static void main(String[] args) {
		Getraenk getraenk1 = new Getraenk("Grosser Kaffee", 1.60, Groesse.Gross);
		
		Backware backware1 = new Backware("aufgebackenes Croissant", 1.30, true);
		
		Mittagsgericht mittagsgericht1 = new Mittagsgericht("vegane bowl", 4.35, true);
		
		Bestellung bestellung1 = new Bestellung();
		bestellung1.produktHinzufuegen(getraenk1);
		bestellung1.produktHinzufuegen(backware1);
		bestellung1.produktHinzufuegen(mittagsgericht1);
		
		
		bestellung1.kassenbonDrucken();
	}

}
