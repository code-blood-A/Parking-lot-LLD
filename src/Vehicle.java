public abstract class Vehicle {
    private String plateNumber;
    private VehicleType type;
    private String color;

    public Vehicle(String plateNumber, VehicleType type, String color) {
        this.plateNumber = plateNumber;
        this.type = type;
        this.color = color;
    }

    public abstract SpotType getRequiredSpotType();

    public String getPlateNumber() {
        return plateNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public String getColor() {
        return color;
    }


}
