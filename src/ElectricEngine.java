public class ElectricEngine implements Engine{
    private int speed;
    @Override
    public void start() {
        speed=0;
        System.out.println("ElectricEngine started");
    }

    @Override
    public void stop() {
        speed=0;
        System.out.println("ElectricEngine stopped");
    }

    @Override
    public void updateSpeed(int carSpeed) {
        System.out.println("ElectricEngine Speed updated to " + carSpeed);
    }

    @Override
    public void increase() {
        speed+=1;
    }

    @Override
    public void decrease() {
        if (speed > 0) {
            speed -= 1;
        }
    }
}
