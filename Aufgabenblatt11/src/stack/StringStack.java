package stack;
/**
 * @author: Erik Hagmüller
 * an interface StringStack which only declares the methods without implementing them.
 */
public interface StringStack {
	
	// insert an element on top of the stack.
	void push(String element);
	
	// erase the element on top of the stack.
	String pop();
	
	// return the element on top of the stack.
	String top();
	
	// return whether the stack is empty or not.
	boolean isEmpty();
	
	
	
	
}
