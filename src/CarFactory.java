public class CarFactory {

    public static CarResponse createCar(String type) {

        if ("gas".equals(type)) {
            return new CarResponse(new Car(new GasEngine()) ,"Gas car created");

        } else if ("electric".equals(type)) {
            return new CarResponse(new Car(new ElectricEngine()), "Electric car created");


        } else if ("hybrid".equals(type)) {
            return new CarResponse(new Car(new HybridEngine()), "Hybrid car created");

        } else {
            return new CarResponse(null, "Invalid type");

        }
    }

    public static CarResponse replaceEngine(Car car,String type) {
        if (car == null) {
            return new CarResponse(null, "Car is null");
        }
        if ("gas".equals(type)) {
            car.setEngine(new GasEngine());
            return new CarResponse(car,"Gas engine replaced");

        } else if ("electric".equals(type)) {
            car.setEngine(new ElectricEngine());
            return new CarResponse(car, "Electric engine replaced");


        } else if ("hybrid".equals(type)) {
            car.setEngine(new HybridEngine());
            return new CarResponse(car, "Hybrid engine replaced");

        } else {
            return new CarResponse(null, "Invalid type");

        }
    }
}
