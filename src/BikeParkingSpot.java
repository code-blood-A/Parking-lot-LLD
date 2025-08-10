
public class BikeParkingSpot implements ParkingSpot {
    private String spotId;
    private boolean isOccupied;
    private SpotType spotType;
    private SpotStatus status;
    private Vehicle parkedVehicle;

    public BikeParkingSpot(String spotId) {
        this.spotId = spotId;
        this.spotType = SpotType.MOTORBIKE;
        this.status = SpotStatus.FREE;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    @Override
    public String getSpotId() {
        return spotId;
    }

    @Override
    public SpotType getSpotType() {
        return spotType;
    }

//    @Override
//    public SpotStatus getStatus() {
//        return status;
//    }
//
//    @Override
//    public Vehicle getParkedVehicle() {
//        return parkedVehicle;
//    }

//    @Override
//    public boolean isAvailable() {
//        return status == SpotStatus.FREE;
//    }

    @Override
    public void assignVehicle(Vehicle vehicle) {
        if (!isOccupied()) {
            throw new IllegalStateException("Spot " + spotId + " is already occupied.");
        }
        this.parkedVehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    @Override
    public void removeVehicle() {
        if (isOccupied()) {
            throw new IllegalStateException("Spot " + spotId + " is already empty.");
        }
        this.parkedVehicle = null;
        this.status = SpotStatus.FREE;
    }

    @Override
    public boolean isOccupied(){
        return isOccupied;
    }

    @Override
    public synchronized void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    @Override
    public String toString() {
        return "BikeParkingSpot{" +
                "spotId='" + spotId + '\'' +
                ", status=" + status +
                ", vehicle=" + (parkedVehicle != null ? parkedVehicle.getPlateNumber() : "empty") +
                '}';
    }
}
