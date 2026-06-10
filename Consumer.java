// Base Class

public abstract class Consumer {
	private String name;
	private int units;

	// Constructor
	public Consumer(String name, int units) {
		this.name = name;
		this.units = units;
	}

	// Getters
	public String getName() {
		return name;
	}

	public int getUnits() {
		return units;
	}
	
	// Abstract method that will be overridden in derived classes
	abstract double calculateBill();

}
