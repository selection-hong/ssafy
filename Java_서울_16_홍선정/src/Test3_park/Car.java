package Test3_park;

public class Car {
	String carNumber;
	String model;
	String onwnerName;
	
	public Car() {
		// TODO Auto-generated constructor stub
	}

	public Car(String carNumber, String model, String onwnerName) {
		super();
		this.carNumber = carNumber;
		this.model = model;
		this.onwnerName = onwnerName;
	}

	public String getCarNumber() {
		return carNumber;
	}

	public void setCarNumber(String carNumber) {
		this.carNumber = carNumber;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getOnwnerName() {
		return onwnerName;
	}

	public void setOnwnerName(String onwnerName) {
		this.onwnerName = onwnerName;
	}

	@Override
	public String toString() {
		return "Car [carNumber=" + carNumber + ", model=" + model + ", onwnerName=" + onwnerName + "]";
	}
	
	
	

}
