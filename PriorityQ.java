
/**
* COP 3530: Project 2 – Stacks and Priority Queues
* <p>
* The PriorityQ class uses a Country[] array to simulate
* the behavior of a Priority Queue. The Country objects are 
* inserted and removed based on a FIFO system, and then
* ranked by Happiness Index in descending order.
*
* @author Holden M. Case
* @version 2/21/2025
*/
public class PriorityQ {
	
	private int size;
	private Country[] countryQueue;
	private int numItems;
	
	/**
	 * The PriorityQ constructor sets the size of the array,
	 * initializes the array, and initializes the counter 
	 * (numItems).
	 * 
	 * @param size is the maximum size of the array.
	 */
	public PriorityQ(int size) {
		this.size = size;
		countryQueue = new Country[size];
		numItems = 0;
	}
	
	/**
	 * The insert method inserts a Country object into the
	 * array. The method loops and finds the correct spot
	 * for the object based on its Happiness Index.
	 * 
	 * @param country is the Country object to be inserted.
	 */
	public void insert(Country country) {
		int i;
		
		if (numItems == 0) {
			countryQueue[numItems++] = country;
		}
		else {
			for (i = numItems - 1; i >= 0; i--) {
				if (country.getHappinessIndex() < countryQueue[i].getHappinessIndex()) {
					countryQueue[i + 1] = countryQueue[i];
				}
				else {
					break;
				}
			}
			countryQueue[i + 1] = country;
			numItems++;
		}
	}
	
	/**
	 * The remove method removes the Country object at
	 * the beginning of the array.
	 * 
	 * @return countryQueue[--numItems] returns the 
	 * Country object, then decrements the number of
	 * items.
	 */
	public Country remove() {
		return countryQueue[--numItems];
	}
	
	/**
	 * The isEmpty method determines whether
	 * the array is populated with any Country
	 * objects.
	 * 
	 * @return (numItems == 0) will give either
	 * true or false.
	 */
	public boolean isEmpty() {
		return (numItems == 0);
	}
	
	/**
	 * The isFull method determines whether
	 * the array is populated with any Country
	 * objects.
	 * 
	 * @return (numItems == size) checks if the 
	 * number of items is equal to the size of 
	 * the array.
	 */
	public boolean isFull() {
		return (numItems == size);
	}
	
	/**
	 * The printPriorityQ method outputs all the data in the array
	 * ranked based on Happiness Index.
	 * 
	 * @param countryQueue is the populated array of Country objects.
	 */
	public static void printPriorityQ(PriorityQ countryQueue) {
		System.out.printf("%-40s %-25s %20s %20s %20s%n", "Name", "Capital", "GDPPC", "APC", "HappinessIndex");
		System.out.println("-------------------------------------------------------------------------------------------"
				+ "-----------------------------------------");
		
		for (int i = countryQueue.numItems - 1; i >= 0; i--) {
			countryQueue.countryQueue[i].printCountry();
		}
	}

	/**
	 * The getter for the size variable.
	 * 
	 * @return size is the maximum size of the array.
	 */
	public int getSize() {
		return size;
	}

	/**
	 * The setter for the size variable.
	 * 
	 * @param size is the new maximum array size.
	 */
	public void setSize(int size) {
		this.size = size;
	}

	/**
	 * The getter for the populated array.
	 * 
	 * @return countryQueue is the populated array.
	 */
	public Country[] getCountryQueue() {
		return countryQueue;
	}

	/**
	 * The setter for the countryQueue array.
	 * 
	 * @param countryQueue is the new populated array.
	 */
	public void setCountryQueue(Country[] countryQueue) {
		this.countryQueue = countryQueue;
	}

	/**
	 * The getter for the variable numItems
	 * 
	 * @return numItems is the amount of objects
	 * in the array.
	 */
	public int getNumItems() {
		return numItems;
	}
	
	/**
	 * The setter for the variable numItems.
	 * 
	 * @param numItems is the new amount of objects in the 
	 * array.
	 */
	public void setNumItems(int numItems) {
		this.numItems = numItems;
	}

}
