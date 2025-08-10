import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {
    private static ParkingLot instance;
    private ParkingStrategy parkingStrategy;
    private final List<ParkingFloor> floors;
    private final Map<String, ParkingTicket> activeTickets;
    private ParkingLot(){
        this.floors = new ArrayList<>();
        this.activeTickets = new ConcurrentHashMap<>();
        this.parkingStrategy = new BestFitStrategy();
    }
    // Singleton access
    public static synchronized ParkingLot getInstance(String name) {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }

    public void displayAllFloorspots(){
        System.out.println("Parking spots floor wise " + ":");
        for(ParkingFloor floor: floors){
            System.out.println("Parking spots floor wise " + floor.getFloorNumber() + ":");
            floor.displayAllSpots();
        }
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle) {
        Optional<ParkingSpot> availableSpot = parkingStrategy.findSpot(floors, vehicle);

        if (availableSpot.isPresent()) {
            ParkingSpot spot = availableSpot.get();
            spot.parkVehicle(vehicle);
            ParkingTicket ticket = new ParkingTicket(vehicle, spot);
            activeTickets.put(vehicle.getPlateNumber(), ticket);
            System.out.printf("%s parked at %s. Ticket: %s\n", vehicle.getPlateNumber(), spot.getSpotId(), ticket.getTicketId());
            return Optional.of(ticket);
        }

        System.out.println("No available spot for " + vehicle.getPlateNumber());
        return Optional.empty();
    }


}
