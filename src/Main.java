import java.util.Optional;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("ParkingLot");

        System.out.println(" add parking floor parking spot");
        ParkingSpot spot1 = ParkingSpotFactory.createSpot("S" + "-" + 1, VehicleType.MOTORBIKE);
        ParkingSpot spot2 = ParkingSpotFactory.createSpot("S" + "-" + 2, VehicleType.MOTORBIKE);

        ParkingFloor floor1 = new ParkingFloor(1);
        ParkingFloor floor2 = new ParkingFloor(2);
        floor1.addSpot(spot1);
        floor1.addSpot(spot2);
        floor2.addSpot(spot1);

        System.out.println("Show spots in floor1");
        floor1.displayAllSpots();

        ParkingLot parkingLotInstance = ParkingLot.getInstance("Infosys");
        parkingLotInstance.addFloor(floor1);
        parkingLotInstance.addFloor(floor2);

        parkingLotInstance.displayAllFloorspots();
        //------------------------------------------
        Vehicle bike = new Bike("DL 1LV 2214", VehicleType.MOTORBIKE,"black");
        Vehicle car = new Car("DL 1LV 5953", VehicleType.CAR, "white");

        // park vehicle
        Optional<ParkingTicket> bikeTicketOpt = parkingLotInstance.parkVehicle(bike);

        ParkingTicket ticket = bikeTicketOpt.orElseThrow();
        ticket.printTicket();
    }
}