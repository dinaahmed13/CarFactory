class CarResponse {
    private Car car;
    private String message;

    public CarResponse(Car car, String message) {
        this.car = car;
        this.message = message;
    }

    public Car getCar() {
        return car;
    }

    public String getMessage() {
        return message;
    }
}