public class Bike extends Vehicle {
    public Bike(String vehicleNumber, VehicleType vehicleType, String colour){
        super(vehicleNumber, vehicleType, colour);
    }
    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.MOTORBIKE;
    }
}
