

import java.util.*;

public class ParkingFloor {
    private int floorNumber;
    private Map<SpotType, List<ParkingSpot>> spotsByType;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spotsByType = new HashMap<>();
    }

    public void addSpot(ParkingSpot spot) {
        spotsByType.computeIfAbsent(spot.getSpotType(), k -> new ArrayList<>()).add(spot);
    }

    public void displayAllSpots() {
        System.out.println("Parking spots on floor " + floorNumber + ":");
        for (Map.Entry<SpotType, List<ParkingSpot>> entry : spotsByType.entrySet()) {
            SpotType type = entry.getKey();
            List<ParkingSpot> spots = entry.getValue();

            System.out.println("Spot Type: " + type);
            for (ParkingSpot spot : spots) {
                System.out.println("   " + spot);
            }
        }
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle) {

        SpotType requiredType = vehicle.getRequiredSpotType(); // You’ll need this in Vehicle

        List<ParkingSpot> spotsForType = spotsByType.get(requiredType);
        if (spotsForType == null || spotsForType.isEmpty()) {
            return Optional.empty(); // No spots of that type
        }

        return spotsForType.stream()
                .filter(spot -> !spot.isOccupied())
                .findFirst();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }
}
