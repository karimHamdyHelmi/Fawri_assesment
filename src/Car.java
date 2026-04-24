public class Car {

    private static final int MAX_SPEED=200;
    private static final int SPEED_STEP=20;

    private Engine engine;
    private int speed =0;
    private boolean running=false;

    public Car(Engine engine){
        this.engine = engine;
    }

    public Engine getEngine(){
        return engine;
    }

    public int getSpeed(){
        return speed;
    }

    public boolean isRunning(){
        return running;
    }

    public void setEngine(Engine engine){
        if (running){
            throw new IllegalStateException("Cannot replace engine while the car is running");
        }
        this.engine = engine;
        System.out.println("Engine replaced with " + engine.getName());
    }

    public void start(){
        if (running){
            System.out.println("Car is already running");
            return;
        }
        engine.startEngine();
        speed=0;
        running=true;
        System.out.println("Car started with " + engine.getName() + " at 0 km/h");
    }

    public void stop(){
        if (!running){
            System.out.println("Car is already stopped");
            return;
        }
        if (speed !=0){
            System.out.println("Cannot stop: car speed must be 0 first (current: " + speed + " km/h)");
            return;
        }
        engine.stopEngine();
        running=false;
        System.out.println("Car stopped");
    }

    public void accelerate() {
        if (!running){
            System.out.println("Start the car before accelerating");
            return;
        }
        if (speed>=MAX_SPEED) {
            System.out.println("Maximum speed reached (" + MAX_SPEED + " km/h)");
            return;
        }
        speed+= SPEED_STEP;
        System.out.println("Accelerate -> "+speed+" km/h");
        engine.onCarSpeedChanged(speed);
    }

    public void brake(){
        if (!running){
            System.out.println("Start the car before braking");
            return;
        }
        if (speed <=0){
            System.out.println("Car is already at 0 km/h");
            return;
        }
        speed-=SPEED_STEP;
        System.out.println("Brake      -> " +speed+" km/h");
        engine.onCarSpeedChanged(speed);
    }
}