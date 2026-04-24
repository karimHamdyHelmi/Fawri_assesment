public class ElectricEngine extends Engine {

    @Override
    public void onCarSpeedChanged(int carSpeed){
        System.out.println(" [ElectricEngine] notified of car speed: "+ carSpeed+" km/h");
    }

    @Override
    public String getName(){
        return "Electric Engine";
    }
}