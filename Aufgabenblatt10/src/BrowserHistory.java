import stack.ArrayStack;
import stack.StringStack;

/**
 * @author: Erik Hagmüller
 */
public class BrowserHistory {

	public static void main(String[] args) {
		StringStack history = new ArrayStack(20);

		while (true) {
			String userInput = In.readString("Bitte geben Sie eine Web-Addresse ein: ");
			if (userInput.equals("back")) {
				history.pop();
			} else {
				history.push(userInput);
			}
			if (history.isEmpty()) {
				System.out.println("Keine Historie mehr verfügbar");
			} else {
				System.out.println("Aufgerufene Seite: " + history.top());
			}
		}

	}

}
