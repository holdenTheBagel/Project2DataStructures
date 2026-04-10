import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
* COP 3530: Project 2 – Stacks and Priority Queues
* <p>
* The Project2 class reads a .csv file with data about 127 countries.
* Each line in the file is stored in a Country object, and placed in
* two separate Country[] arrays. One array simulates a Stack, and the 
* other simulates a Priority Queue. From there, a user can choose from 
* 6 different methods, which can pop/remove a Country object from the
* data structure, insert a new Country object into the data structure,
* or output the data to the console.
*
* @author Holden M. Case
* @version 2/21/2025
*/
public class Project2 {
	
	/**
	 * Default constructor (not used).
	 */
	public Project2() {
		
	}
	
	/**
	* The main method of the program is responsible for prompting the
	* user for the data file and repeatedly reading menu input values.
	* A call to the appropriate method is made for each input value, or
	* the program is exited if 7 is entered.
	*
	* @param args is user input from the console.
	*/
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int input = 0;
		String fileName;
		System.out.println("Enter filename:");
		fileName = in.next();
		Object[] populatedArrays = readData(fileName);
		Stack countryStack = (Stack) populatedArrays[0];
		PriorityQ countryQueue = (PriorityQ) populatedArrays[1];
		in.nextLine();
		boolean exit = false;
		
		while (!exit) {
			boolean validInput = false;
			printMenu();
			while (!validInput) {
				try {
					input = in.nextInt();
					if (input >= 1 && input <= 7) {
						validInput = true;
					} else {
						System.out.println("Invalid choice! Enter 1-7: ");
					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid choice! Enter 1-7: ");
					in.next();
				}
				
			}
						
			if (input == 1) {
				Stack.printStack(countryStack);
			}
			
			else if (input == 2) {
				if (countryStack.isEmpty()) {
					System.out.println("Stack is Empty!");
				} else {
					countryStack.pop();
					System.out.println("One country is popped from stack.");
				}
				
			}
			
			else if (input == 3) {
				if (countryStack.isFull()) {
					System.out.println("Stack is full!");
				}
				else {
					String[] data = new String[127];
					in.nextLine();
					System.out.println("Name of country:");
					data[0] = in.nextLine();
					System.out.println("Capital of country:");
					data[1] = in.nextLine();
					System.out.println("Population of country:");
					data[2] = in.nextLine();
					System.out.println("GDP of country:");
					data[3] = in.nextLine();
					System.out.println("Area of country:");
					data[4] = in.nextLine();
					System.out.println("Happiness Index of country:");
					data[5] = in.nextLine();

					Country country = new Country(data[0], data[1], Integer.parseInt(data[2]), 
					Float.parseFloat(data[3]), Double.parseDouble(data[4]), Double.parseDouble(data[5]));
					countryStack.push(country);
					System.out.println("One country " + country.getName() + " is pushed onto stack.");
				}
				
			}
			else if (input == 4) {
				PriorityQ.printPriorityQ(countryQueue);
			}
			else if (input == 5) {
				if (countryQueue.isEmpty()) {
					System.out.println("Queue is Empty!");
				} else {
					countryQueue.remove();
					System.out.println("One country is removed from priority queue.");
				}
				
			}
			else if (input == 6) {
				if (countryQueue.isFull()) {
					System.out.println("Queue is full!");
				}
				else {
					String[] data = new String[127];
					in.nextLine();
					System.out.println("Name of country:");
					data[0] = in.nextLine();
					System.out.println("Capital of country:");
					data[1] = in.nextLine();
					System.out.println("Population of country:");
					data[2] = in.nextLine();
					System.out.println("GDP of country:");
					data[3] = in.nextLine();
					System.out.println("Area of country:");
					data[4] = in.nextLine();
					System.out.println("Happiness Index of country:");
					data[5] = in.nextLine();

					Country country = new Country(data[0], data[1], Integer.parseInt(data[2]), 
					Float.parseFloat(data[3]), Double.parseDouble(data[4]), Double.parseDouble(data[5]));
					countryQueue.insert(country);
					System.out.println("One country " + country.getName() + " is inserted onto priority queue.");
				}
			}
			else {
				exit = true;
			}
			
		}
		in.close();

	}
	
	/**
	* The readData method is responsible for reading the data from a
	* .csv file and populating an array with said data.
	*
	* @param fileName is the name of the .csv file to be read.
	* @return Object[] arrays populated with the appropriate data.
	*/
	public static Object[] readData(String fileName) {
		String[] data = new String[127];
		Stack countryStack = new Stack(127);
		PriorityQ countryQueue = new PriorityQ(127);
		String line;
		int index = 0;
		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
			reader.readLine();
			while ((line = reader.readLine()) != null) {
				data = line.split(",");
				Country country = new Country(data[0], data[1], Integer.parseInt(data[2]), 
				Float.parseFloat(data[3]), Double.parseDouble(data[4]), Double.parseDouble(data[5]));
				countryStack.push(country);
				countryQueue.insert(country);
				index++;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("Stack created of " + index + " countries.\nPriority queue created of " 
		+ index + " countries.");
		return new Object[]{countryStack, countryQueue};
	}
	
	/**
	* The printMenu method, as the name suggests, prints
	* the menu options for the user to choose from.
	*
	*/
	public static void printMenu() {
			
			System.out.println();
			System.out.println("1) Print stack\r\n"
					+ "2) Pop a country object from stack\r\n"
					+ "3) Push a country object onto stack\r\n"
					+ "4) Print priority queue\r\n"
					+ "5) Remove a country object from priority queue\r\n"
					+ "6) Insert a country object into priority queue\r\n"
					+ "7) Exit");
		}

}
