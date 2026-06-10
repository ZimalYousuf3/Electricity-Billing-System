
public class Industrial extends Consumer {

	public Industrial (String name, int units) {
		super (name, units);
	}

	@Override
	double calculateBill() {
		return getUnits() * 40;
	}

}
