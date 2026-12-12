
public class Application {

	public static void main(String[] args) {
		Backware backware1 = new Backware("croissant", 1.30, true);
		System.out.println(backware1.zubereiten());
		backware1.druckeInfo();
		System.out.println(backware1.berechnePreis());

	}

}
