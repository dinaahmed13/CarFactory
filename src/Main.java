//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CarResponse car1=CarFactory.createCar("guus");
        System.out.println(car1.getMessage());
        System.out.println("________________________________");
        CarResponse car=CarFactory.createCar("gas");
        System.out.println(car.getMessage());
        if (car.getCar() != null) {
            car.getCar().start();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().brake();
            car.getCar().stop();
            car.getCar().brake();
            car.getCar().brake();
            car.getCar().brake();
            car.getCar().stop();
            System.out.println("________________________________");

            CarFactory.replaceEngine(car.getCar(),"electric");
            car.getCar().start();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().brake();
            car.getCar().stop();
            car.getCar().brake();
            car.getCar().stop();
            System.out.println("________________________________");
            CarFactory.replaceEngine(car.getCar(),"hybrid");
            car.getCar().start();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().accelerate();
            car.getCar().brake();
            car.getCar().stop();
            car.getCar().brake();
            car.getCar().stop();

        } else {
            System.out.println(car.getMessage());
        }



    }
}