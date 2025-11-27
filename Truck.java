//Carter Medlin
public class Truck extends Vehicle{

	//instance variables
	private double towingCapacity;
	private double loadCapacity;
	
	//default constructor
	public Truck() {
		super();
		this.towingCapacity = 0.0;
		this.loadCapacity = 0.0;
	}
	
	//parameterized constructor
	public Truck(String xManufacturer, int xCylinders, String xOwner, double xLoadCapacity, double xTowingCapacity) {
		super(xManufacturer, xCylinders, xOwner);
		this.setTowingCapacity(xTowingCapacity);
		this.setLoadCapacity(xLoadCapacity);
	}
	
	//accessors
	public double getTowingCapacity() {
		return this.towingCapacity;
	}
	
	public double getLoadCapacity() {
		return this.loadCapacity;
	}
	
	//mutators
	public void setTowingCapacity(double xTowingCapacity) {
		if(xTowingCapacity >= 0) {
			this.towingCapacity = xTowingCapacity;
		} else {
			System.out.println("Invalid value entered for truck towing capacity.");
		}
	}
	
	public void setLoadCapacity(double xLoadCapacity) {
		if(xLoadCapacity >= 0) {
			this.loadCapacity = xLoadCapacity;
		} else {
			System.out.println("Invalid value entered for truck load capacity.");
		}
	}
	
	//other methods
	public boolean equals(Truck t) {
		return super.equals(t) && this.loadCapacity == t.getLoadCapacity() && this.towingCapacity == t.getTowingCapacity();
	}
	
	public String toString() {
		return super.toString() + "\nTowing Capacity: " + this.towingCapacity + "\nLoad Capacity: " + this.loadCapacity;
	}
}
