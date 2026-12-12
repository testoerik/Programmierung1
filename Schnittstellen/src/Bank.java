/**
 * @author: Erik Hagmüller
 */
public class Bank implements FinancialInstitution {
	private double totalSavings;
	
	@Override
	public boolean deposit(double amount) {
		totalSavings += amount;
		return true;
	}
	
	/**implementation of withdraw in Bank differs from implementation in LoanShark*/
	@Override
	public boolean withdraw(double amount) {
		if (totalSavings >= amount) {
			totalSavings -= amount;
			return true;
		} else {
			return false;
		}
	}
}
