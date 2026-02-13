package Test3_park;

import java.util.ArrayList;
import java.util.List;

public class ParkingManager {
	private List<Car> parkedCars = new ArrayList<>();

//	public Car instance=new ParkingManager();

	public ParkingManager() {

	}

	// 입차
	public boolean in(Car car) {
		return parkedCars.add(car);
	}

	// 출차
	public void out(String carNumber) {
		for (int i = 0; i < parkedCars.size(); i++) {
			if (parkedCars.get(i).getCarNumber().equals(carNumber)) {
				parkedCars.remove(i);
			}
		}
	}

	// 특정 차량 주차여부 확인
	public Car[] isParked(String carNumber) {
		List<Car> arr = new ArrayList<>();
		for (Car c : parkedCars) {
			if (c.getCarNumber().equals(carNumber)) {
				arr.add(c);
			}
		}
		return arr.toArray(new Car[0]);

	}

	// 주차된 차량 수 확인
	public int getParkedCount() {
		int cnt = 0;
		for (int i = 0; i < parkedCars.size(); i++) {
			parkedCars.get(i);
			cnt++;
		}
		return cnt;

	}
}