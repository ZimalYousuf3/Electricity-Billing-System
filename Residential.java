
public class Residential extends Consumer {

	public Residential(String name, int units) {
		super (name, units);
	}

	@Override
	double calculateBill() {
		return getUnits() * 15;
	}

}
