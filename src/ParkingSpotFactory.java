

public class ParkingSpotFactory {
    public static ParkingSpot createSpot(String spotId, VehicleType vehicleType) {
        switch (vehicleType) {
            case MOTORBIKE:
                return new BikeParkingSpot(spotId);
            case CAR:
                return new BikeParkingSpot(spotId);
            default:
                throw new IllegalArgumentException("Unsupported vehicle type: " + vehicleType);
        }
    }
}
