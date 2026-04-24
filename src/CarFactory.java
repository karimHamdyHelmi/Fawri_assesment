public class CarFactory {

    public Car createCar(EngineType type){
        Engine engine=createEngine(type);
        System.out.println("Factory: built new car with " +engine.getName());
        return new Car(engine);
    }

    public void replaceEngine(Car car, EngineType type){
        Engine engine=createEngine(type);
        System.out.println("Factory: replacing engine -> "+engine.getName());
        car.setEngine(engine);
    }

    private Engine createEngine(EngineType type){
        switch (type){
            case GAS:
                return new GasEngine();
            case ELECTRIC:
                return new ElectricEngine();
            case HYBRID:
                return new HybridEngine();
            default:
                throw new IllegalArgumentException("Unknown engine type: " +type);
        }
    }
}
