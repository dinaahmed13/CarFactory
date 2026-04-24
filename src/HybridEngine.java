
public class HybridEngine implements Engine{
    private int speed;
    private GasEngine gasEngine=new GasEngine();
    private ElectricEngine electricEngine=new ElectricEngine();
    @Override
    public void start() {
        speed=0;
        System.out.println("HybridEngine started");
    }

    @Override
    public void stop() {
        speed=0;
        System.out.println("HybridEngine stopped");
    }

    @Override
    public void updateSpeed(int carSpeed) {
        if(carSpeed <50){
            electricEngine.updateSpeed(carSpeed);
        }else{
            gasEngine.updateSpeed(carSpeed);
        }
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
