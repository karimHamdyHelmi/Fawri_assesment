public abstract class Engine{
    protected int speed=0;

    public void increase(){
        speed++;
    }

    public void decrease(){
        if(speed> 0) {
            speed--;
        }
    }


    public int getSpeed(){
        return speed;
    }

    public void startEngine(){
        speed =0;
    }

    public void stopEngine(){
        while(speed>0){

            decrease();
        }
    }

    public abstract void onCarSpeedChanged(int carSpeed);

    public abstract String getName();
}
