/**
 * @author: Erik Hagmüller
 */
public class CafeTest {

	public static void main(String[] args) {
		Getraenk getraenk1 = new Getraenk("Grosser Kaffee", 1.60, Groesse.Gross);
		System.out.println(getraenk1.zubereiten());
		System.out.println(getraenk1.berechnePreis());
	}

}
