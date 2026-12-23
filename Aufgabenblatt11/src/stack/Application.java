package stack;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RecursiveStack a = new RecursiveStack();
		a.setTopElement("a");
		System.out.println(a.getTopElement() + "->" + a.getLowerStack());
		
		a.push("b");
		System.out.println(a.getTopElement() + "->" + a.getLowerStack());
	}

}
