public class GasEngine extends Engine{

    @Override
    public void onCarSpeedChanged(int carSpeed){
        System.out.println("  [GasEngine] notified of car speed: "+carSpeed+" km/h");
    }

    @Override
    public String getName(){
        return "Gas Engine";
    }
}