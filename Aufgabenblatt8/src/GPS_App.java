/**
 * this class tests the GlobalPosition class.
 */
public class GPS_App {

	public static void main(String[] args) {

		/**
		 * c)
		 */
		GlobalPosition offenburg = new GlobalPosition(48.473451, 7.9498017);
		GlobalPosition sydney = new GlobalPosition(-33.867487, 151.206990);

		System.out.println("Der Längengrad der Stadt Offenburg beträgt " + offenburg.longitude() + ", der Breitengrad "
				+ offenburg.latitude() + ".");
		System.out.println("Der Längengrad der Stadt Sydney beträgt " + sydney.longitude() + ", der Breitengrad "
				+ sydney.longitude() + ".");

		if (offenburg.isNorthOf(sydney)) {
			System.out.println("Offenburg liegt nördlicher von Sydney.");
		} else {
			System.out.println("Offenburg liegt nicht nördlicher von Sydney.");
		}
		if (offenburg.isEastOf(sydney)) {
			System.out.println("Offenburg liegt westlicher von Sydney.");
		} else {
			System.out.println("Offenburg liegt nicht westlicher von Sydney.");
		}

		/**
		 * we test for invalid values
		 */
		GlobalPosition invalidPos1 = new GlobalPosition(-100, 140);
		System.out.println(
				"invalidPos1 ist eine ungültige Koordinate, daher sollte die Koordinate (0, 0) zurückgegeben werden: ("
						+ invalidPos1.longitude() + ", " + invalidPos1.latitude() + ")");
		GlobalPosition invalidPos2 = new GlobalPosition(30, -185);
		System.out.println(
				"invalidPos2 ist eine ungültige Koordinate, daher sollte die Koordinate (0, 0) zurückgegeben werden: ("
						+ invalidPos1.longitude() + ", " + invalidPos1.latitude() + ")");
		/**
		 * we test the equals() method
		 */
		GlobalPosition pos1 = new GlobalPosition(30, 180.0);
		GlobalPosition pos2 = new GlobalPosition(35, -180.0);
		System.out.println("Objekte pos1 und pos2 liegen auf dem gleichen Längengrad. Die überschriebene equals()-Methode sollte daher wahr zurückgegeben: "+pos1.equals(pos2));
	}

}
