
public class Event {
	String about;
	int duration;
	
	/**override toString() method*/
	@Override
	public String toString() {
		return String.format("%s[about=%s, duration=%d]", getClass().getSimpleName(), about, duration);
	}
}
