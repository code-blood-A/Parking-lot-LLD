public class Car extends Vehicle{
    public Car(String vehicleNumber, VehicleType vehicleType, String colour){
        super(vehicleNumber, vehicleType, colour);
    }

    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.COMPACT;
    }
}
