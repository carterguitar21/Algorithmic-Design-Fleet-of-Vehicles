//Carter Medlin
public class Car extends Vehicle{

	//instance variables
	private double mileage;
	private int passengers;
	
	//default constructor
	public Car() {
		super();
		this.mileage = 0.0;
		this.passengers = 0;
	}
	
	//parameterized constructor
	public Car(String xManufacturer, int xCylinders, String xOwner, double xMileage, int xPassengers) {
		super(xManufacturer, xCylinders, xOwner);
		this.setMileage(xMileage);
		this.setPassengers(xPassengers);
	}
	
	//accessors
	public double getMileage() {
		return this.mileage;
	}
	
	public int getPassengers() {
		return this.passengers;
	}
	
	//mutators
	public void setMileage(double xMileage) {
		if(xMileage >= 0) {
			this.mileage = xMileage;
		} else {
			System.out.println("Invalid value entered for car gas mileage.");
		}
	}
	
	public void setPassengers(int xPassengers) {
		if(xPassengers >= 0) {
			this.passengers = xPassengers;
		} else {
			System.out.println("Invalid value entered for number of passengers.");
		}
	}
	
	//other methods
	public boolean equals(Car c) {
		return super.equals(c) && this.mileage == c.getMileage() && this.passengers == c.getPassengers();
	}
	
	public String toString() {
		return super.toString() + "\nGas Mileage: " + this.mileage + " gallons" + "\nNumber of passengers: " + this.passengers;
	}
}
