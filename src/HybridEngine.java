public class HybridEngine extends Engine{

    private static final int ELECTRIC_THRESHOLD= 50;

    private final GasEngine gasEngine=new GasEngine();
    private final ElectricEngine electricEngine=new ElectricEngine();
    private Engine active=null;

    @Override
    public void startEngine(){
        super.startEngine();
        gasEngine.startEngine();
        electricEngine.startEngine();
        active =null;
    }

    @Override
    public void stopEngine(){
        super.stopEngine();
        gasEngine.stopEngine();
        electricEngine.stopEngine();
        active=null;
    }

    @Override
    public void onCarSpeedChanged(int carSpeed) {
        Engine desired=(carSpeed<ELECTRIC_THRESHOLD)?electricEngine : gasEngine;

        if (active!=desired){
            if (active!=null) {
                System.out.println("  [HybridEngine] switching off "+active.getName());
                active.stopEngine();
            }
            active=desired;
            System.out.println("  [HybridEngine] switching on "+active.getName());
        }
        active.onCarSpeedChanged(carSpeed);
    }

    @Override
    public String getName(){
        return "Hybrid Engine";
    }
}