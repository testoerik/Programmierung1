/**
 * @author: Erik Hagmüller
 * class that implements FinancialInstitution interface.
 */
public class LoanShark implements FinancialInstitution {
	private double balance;
	
	// getter for balance.
	public double getBalance() {
		return balance;
	}

	@Override
	// Geld einzahlen
	public boolean deposit(double amount) {
		// increment the balance.
		balance += amount;
		return true;
	}
	
	@Override
	// Geld auszahlen
	public boolean withdraw(double amount) {
		// decrement the balance.
		balance -= amount;
		return true;
	}
	
	@Override
	public String toString() {
		return "LoanShark[balance="+balance+']';
	}
	
}
