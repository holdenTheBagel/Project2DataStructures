
/**
* COP 3530: Project 2 – Stacks and Priority Queues
* <p>
* The Stack class uses a Country[] array to simulate
* the behavior of a Stack. The Country objects are 
* inserted and removed based on a LIFO system.
*
* @author Holden M. Case
* @version 2/21/2025
*/
public class Stack {
	private int size;
	private Country[] countryStack;
	private int top;
	
	/**
	 * The Stack constructor sets the size of the array,
	 * initializes the array, and initializes the counter
	 * that keeps track of the object on top of the stack.
	 * 
	 * @param size is the maximum size of the array.
	 */
	public Stack (int size) {
		this.size = size;
		countryStack = new Country[size];
		top = -1;
	}

	/**
	 * The getter for the populated array.
	 * 
	 * @return countryStack is the populated 
	 * array.
	 */
	public Country[] getCountryStack() {
		return countryStack;
	}

	/**
	 * The setter for the array.
	 * 
	 * @param countryStack is the new populated
	 * array.
	 */
	public void setCountryStack(Country[] countryStack) {
		this.countryStack = countryStack;
	}

	/**
	 * The getter for the size variable.
	 * 
	 * @return size is the maximum size
	 * of the array.
	 */
	public int getSize() {
		return size;
	}

	/**
	 * The setter for the size variable.
	 * 
	 * @param size is the new maximum size
	 * of the array.
	 */
	public void setSize(int size) {
		this.size = size;
	}
	
	/**
	 * The push method inserts a new Country
	 * object onto the top of the array/stack.
	 * 
	 * @param country is the Country object to
	 * be inserted at the top of the array/stack.
	 */
	public void push(Country country) {
		countryStack[++top] = country;
	}
	
	/**
	 * The pop method retrieves the Country object
	 * from the top of the array/stack.
	 *  
	 * @return countryStack[top--] returns the object
	 * on top then decrements the top variable.
	 */
	public Country pop() {
		return countryStack[top--];
	}
	
	/**
	 * The peek method retrieves the Country object
	 * on the top of the array/stack.
	 * 
	 * @return countryStack[top] is the object on top
	 * of the array/stack.
	 */
	public Country peek() {
		return countryStack[top];
	}
	
	/**
	 * The isEmpty method determines whether
	 * the array is populated with any Country
	 * objects.
	 * 
	 * @return (top == -1) will give either
	 * true or false.
	 */
	public boolean isEmpty() {
		return (top == -1);
	}
	
	/**
	 * The isFull method determines whether
	 * the array is populated with any Country
	 * objects.
	 * 
	 * @return (numItems == size - 1) checks if the 
	 * number of items is equal to the size of 
	 * the array.
	 */
	public boolean isFull() {
		return (top == size - 1);
	}
	
	/**
	 * The printStack method outputs all the data in the array
	 * from top to bottom
	 * 
	 * @param countryStack is the populated array of Country objects.
	 */
	public static void printStack(Stack countryStack) {
		System.out.printf("%-40s %-25s %20s %20s %20s%n", "Name", "Capital", "GDPPC", "APC", "HappinessIndex");
		System.out.println("-------------------------------------------------------------------------------------------"
				+ "-----------------------------------------");
		
		for (int i = countryStack.top; i >= 0; i--) {
			countryStack.countryStack[i].printCountry();
		}
	}

}
