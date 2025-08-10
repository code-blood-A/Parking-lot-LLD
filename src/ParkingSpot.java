
public interface ParkingSpot {
    String getSpotId();
    SpotType getSpotType();
//    SpotStatus getStatus();
//    Vehicle getParkedVehicle();
    boolean isOccupied();
    void assignVehicle(Vehicle vehicle);
    void removeVehicle();
    void parkVehicle(Vehicle vehicle) ;
}
