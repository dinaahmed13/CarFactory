public class GasEngine implements Engine{
    private int speed;
    @Override
    public void start() {
        speed=0;
        System.out.println("GasEngine started");
    }

    @Override
    public void stop() {
        speed=0;
        System.out.println("GasEngine stopped");
    }

    @Override
    public void updateSpeed(int carSpeed) {
        System.out.println("GasEngine Speed updated to " + carSpeed);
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
