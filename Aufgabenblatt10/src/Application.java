
public class Application {

	public static void main(String[] args) {
		// test the push method.
		ArrayStack arrayStack = new ArrayStack(3);
		arrayStack.push("ab");
		arrayStack.push("erik");
		arrayStack.push("sami");
		arrayStack.push("linda");
		arrayStack.push("Sami");
		System.out.println(arrayStack.toString()); 
		
		// test the pop method.
		System.out.println(arrayStack.pop());
		System.out.println(arrayStack.toString());
		
		// test top() method.
		System.out.println(arrayStack.top());
		
		// test isEmpty() method
		System.out.println(arrayStack.isEmpty());
 	}

}
