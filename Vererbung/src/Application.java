/**
 * @author: Erik Hagmüller
 */
public class Application {
	public static void main(String[] args) {
	/**variable of type Workout*/
	Workout running = new Workout();
	running.about = "Go for a run";
	running.duration = 60;
	running.caloriesBurned = 250;
	IO.println(running);
	}
}
