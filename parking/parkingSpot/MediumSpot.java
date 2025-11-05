package parking.parkingSpot;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class MediumSpot implements ParkingSpot{

    private final int spotId;
    Vehicle vehicle;
    public MediumSpot(int spotId) {
        this.spotId = spotId;
    }

    @Override
    public boolean isAvailable() {
        if(vehicle==null){
            //System.out.println("No Slot available");
            return false;
        }
        return true;
    }

    @Override
    public void occupy(Vehicle vehicle1) {

        if(vehicle!=null){
            System.out.println("Medium Slot not available");
            return;
        }
        this.vehicle=vehicle1;
    }

    @Override
    public void vacate(Vehicle vehicle) {

        this.vehicle=null;
    }

    @Override
    public VehicleSize getSpotSize() {
        return VehicleSize.MEDIUM;
    }

    @Override
    public int getSpotNumber() {
        return spotId;
    }
}
