
public class Workout extends Event {
	// additional variable
	int caloriesBurned;
	
	@Override
	public String toString() {
		return String.format("%s[caloriesBurned=%d]", super.toString(), caloriesBurned);
	}
}
