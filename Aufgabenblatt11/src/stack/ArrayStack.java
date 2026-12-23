package stack;
/**
 * @author: Erik Hagmüller
 */
public class ArrayStack implements StringStack {
	private String elements[]; // array which saves the elements.

	private int currentSize;

	public ArrayStack(int capacity) {

		this.elements = new String[capacity]; // initialize new array with length capacity.
		this.currentSize = 0;
	}

	// temporary method for testing
	@Override
	public String toString() {
		return "currentSize=" + this.currentSize + ", elements=" + java.util.Arrays.toString(this.elements);
	}

	@Override
	public void push(String element) {
		if (currentSize == this.elements.length) {
			String temp1 = this.elements[0];
			this.elements[0] = element;

			for (int i = 1; i < this.elements.length; i++) {
				String temp2 = this.elements[i];
				this.elements[i] = temp1;
				temp1 = temp2;
			}

		} else {
			this.elements[this.currentSize] = element;
			this.currentSize++;
		}
	}

	@Override
	public String pop() {
		if (isEmpty()) {
			return null;
		}
		String temp3 = this.elements[this.currentSize - 1];
		this.elements[this.currentSize - 1] = null;
		this.currentSize--;
		return temp3;
	}

	@Override
	public String top() {
		if (isEmpty()) {
			return null;
		}
		return this.elements[this.currentSize - 1];
	}

	@Override
	public boolean isEmpty() {
		return (this.currentSize == 0);
	}
}
