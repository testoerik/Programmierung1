package stack;
/**
 * @author: Erik Hagmueller
 */
public class RecursiveStack implements StringStack {
	// additional property
	private String topElement;
	private RecursiveStack lowerStack;
	
	public RecursiveStack() {
		this.topElement = null;
		this.lowerStack = null;
	}
	
	private RecursiveStack(RecursiveStack original) {
		this.topElement = original.topElement;
		this.lowerStack = original.lowerStack;
	}

	@Override
	public void push(String element) {
		this.lowerStack = new RecursiveStack(this);
		this.topElement = element;
		
	}

	@Override
	public String pop() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String top() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}

	public String getTopElement() {
		return topElement;
	}

	public void setTopElement(String topElement) {
		this.topElement = topElement;
	}

	public RecursiveStack getLowerStack() {
		return lowerStack;
	}

	public void setLowerStack(RecursiveStack lowerStack) {
		this.lowerStack = lowerStack;
	}

}
