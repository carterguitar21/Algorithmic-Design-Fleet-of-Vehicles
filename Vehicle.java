//Carter Medlin
public class Vehicle {

	//instance variables
	private String manufacturer;
	private int cylinders;
	private String owner;
	
	//default constructor
	public Vehicle() {
		this.manufacturer = "unknown";
		this.cylinders = 1;
		this.owner = "Not owned";
	}
	
	//parameterized constructor
	public Vehicle(String xManufacturer, int xCylinders, String xOwner) {
		this.setManufacturer(xManufacturer);
		this.setCylinders(xCylinders);
		this.setOwner(xOwner);
	}
	
	//accessors
	public String getManufacturer() {
		return this.manufacturer;
	}
	
	public int getCylinders() {
		return this.cylinders;
	}
	
	public String getOwner() {
		return this.owner;
	}
	
	//mutators
	public void setManufacturer(String xManufacturer) {
		this.manufacturer = xManufacturer;
	}
	
	public void setCylinders(int xCylinders) {
		if(xCylinders > 0) {
			this.cylinders = xCylinders;
		} else {
			System.out.println("Invalid value entered for number of cylinders.");
		}
	}
	
	public void setOwner(String xOwner) {
		this.owner = xOwner;
	}
	
	//other methods
	public boolean equals(Vehicle v) {
		return this.manufacturer.equalsIgnoreCase(v.getManufacturer()) && this.cylinders == v.getCylinders() && this.owner.equalsIgnoreCase(v.getOwner());
	}
	
	public String toString() {
		return "Manufacturer's Name: " + this.manufacturer + "\nNumber of Cylinders: " + this.cylinders + "\nOwner's Name: " + this.owner;
	}
}
