public class Main {

    public static void main(String[] args){
        CarFactory factory=new CarFactory();

        section("Gas car: full lifecycle");
        Car gasCar=factory.createCar(EngineType.GAS);
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.brake();
        gasCar.brake();
        gasCar.stop();

        section("Electric car: full lifecycle");
        Car electricCar = factory.createCar(EngineType.ELECTRIC);
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.brake();
        electricCar.stop();

        section("Hybrid car: crosses the 50 km/h threshold both ways");
        Car hybridCar=factory.createCar(EngineType.HYBRID);
        hybridCar.start();
        for(int i=0; i<6;i++) {
            hybridCar.accelerate();
        }
        for(int i=0;i<6;i++) {
            hybridCar.brake();
        }
        hybridCar.stop();

        section("Edge case: stop is rejected while still moving");
        Car car=factory.createCar(EngineType.GAS);
        car.start();
        car.accelerate();
        car.stop();
        car.brake();
        car.stop();


        section("Edge case: accelerate past 200 km/h is clamped");
        Car fastCar=factory.createCar(EngineType.ELECTRIC);
        fastCar.start();
        for(int i=0;i<12;i++){
            fastCar.accelerate();
        }
        for(int i=0;i<12;i++){
            fastCar.brake();
        }
        fastCar.stop();

        section("Engine replacement on an existing car");
        Car swapCar=factory.createCar(EngineType.GAS);
        System.out.println("Initial engine: "+swapCar.getEngine().getName());
        factory.replaceEngine(swapCar,EngineType.HYBRID);
        System.out.println("Now has: " +swapCar.getEngine().getName());
        swapCar.start();
        swapCar.accelerate();
        swapCar.accelerate();
        swapCar.accelerate();
        swapCar.brake();
        swapCar.brake();
        swapCar.brake();
        swapCar.stop();

        section("Engine Test: internal +1/-1 operations");
        Engine demoEngine=new GasEngine();
        demoEngine.startEngine();
        System.out.println("Engine speed after start: "+demoEngine.getSpeed());
        demoEngine.increase();
        demoEngine.increase();
        demoEngine.increase();
        System.out.println("After 3 increases:        "+demoEngine.getSpeed());
        demoEngine.decrease();
        System.out.println("After 1 decrease:         "+demoEngine.getSpeed());
        demoEngine.stopEngine();
        System.out.println("After stopEngine:         "+demoEngine.getSpeed());
    }
    

    private static void section(String title) {
        System.out.println();
        System.out.println("=== " +title+" ===");
    }
}