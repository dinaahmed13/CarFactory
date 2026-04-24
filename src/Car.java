public class Car {
    private Engine engine;
    private int speed;

    public Car(Engine engine){
      this.engine=engine;
    }
    public void start(){
        this.speed=0;
        engine.start();
    }
    public void stop(){
        if(speed==0){
            engine.stop();
        }else{
            System.out.println("Stop the car first");
        }

    }
    public void accelerate(){
        if(speed<200){
            speed+=20;
            engine.updateSpeed(speed);
        }
    }
    public void brake(){
        if (speed > 0) {
            speed -= 20;
            if (speed < 0) {
                speed = 0;
            }
            engine.updateSpeed(speed);
        }

    }

    public void setEngine(Engine engine){
        this.engine=engine;
    }

}
