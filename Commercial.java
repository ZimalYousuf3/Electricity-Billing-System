
public class Commercial extends Consumer {

	public Commercial(String name, int units) {
		super (name, units);
	}

	@Override
	double calculateBill() {
		return getUnits() * 25;
	}

}
