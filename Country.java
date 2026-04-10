/**
* COP 3530: Project 2 – Stacks and Priority Queues
* <p>
* The Country class is the framework for each object stored
* in the Country[] array. The class includes a constructor
* with all variable to be read in from the .csv file, a getter 
* and setter for each variable, and a method to print a single
* Country object.
*
* @author Holden M. Case
* @version 2/21/2025
*/
public class Country {
	private String name;
	private String capital;
	private int population;
	private float gdp;
	private double area;
	private double happinessIndex;
	
	/**
	* The Country constructor creates the ability for a Country object 
	* to be created.
	*
	* @param name is the name of the Country.
	* @param capital is the capital of the Country.
	* @param population is the population of the Country.
	* @param gdp is the gross domestic product of the Country.
	* @param area is the total area of the Country.
	* @param happinessIndex is the happiness index of the Country.
	*/
	public Country(String name, String capital, int population, float gdp, double area, double happinessIndex) {
		this.name = name;
		this.capital = capital;
		this.population = population;
		this.gdp = gdp;
		this.area = area;
		this.happinessIndex = happinessIndex;
	}

	/**
	* getName is the getter method for the country name.
	* 
	*@return name is the country name.
	*/
	public String getName() {
		return name;
	}

	/**
	* setName is the setter method for the country name.
	* 
	*@param name is the country name.
	*/
	public void setName(String name) {
		this.name = name;
	}

	/**
	* getCapital is the getter method for the country capital.
	* 
	*@return capital is the country capital.
	*/
	public String getCapital() {
		return capital;
	}

	/**
	* setCapital is the setter method for the country capital.
	* 
	*@param capital is the country capital.
	*/
	public void setCapital(String capital) {
		this.capital = capital;
	}

	/**
	* getPopulation is the getter method for the country population.
	* 
	*@return population is the country population.
	*/
	public int getPopulation() {
		return population;
	}

	/**
	* setPopulation is the setter method for the country population.
	* 
	*@param population is the country population.
	*/
	public void setPopulation(int population) {
		this.population = population;
	}

	/**
	* getGdp is the getter method for the country GDP.
	* 
	*@return gdp is the country gdp.
	*/
	public float getGdp() {
		return gdp;
	}

	/**
	* setGdp is the setter method for the country GDP.
	* 
	*@param gdp is the country gdp.
	*/
	public void setGdp(float gdp) {
		this.gdp = gdp;
	}

	/**
	* getArea is the getter method for the country area.
	* 
	*@return area is the country's area.
	*/
	public double getArea() {
		return area;
	}

	/**
	* setArea is the setter method for the country area.
	* 
	*@param area is the country's area.
	*/
	public void setArea(double area) {
		this.area = area;
	}

	/**
	* getHappinessIndex is the getter method for the country happiness index.
	* 
	*@return happinessIndex is the country's happiness index.
	*/
	public double getHappinessIndex() {
		return happinessIndex;
	}

	/**
	* setHappinessIndex is the setter method for the country happiness index.
	* 
	*@param happinessIndex is the country's happiness index.
	*/
	public void setHappinessIndex(double happinessIndex) {
		this.happinessIndex = happinessIndex;
	}
	
	/**
	* The printCountry method outputs the information
	* for a single Country object.
	* 
	*/
	public void printCountry() {
		double apc = area / population;
		float gdppc = gdp / population;
		
		System.out.printf("%-40s %-25s %20.3f %20.6f %20.3f%n", name, capital, gdppc, apc, happinessIndex);
		
		
	}

}