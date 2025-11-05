package parking.parkingSpot;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class SmallSpot implements ParkingSpot{

   private final int spotId;
    Vehicle vehicle;

    public SmallSpot(int spotId){
        this.spotId=spotId;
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
                System.out.println("Small Slot not available");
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
        return VehicleSize.SMALL;
    }

    @Override
    public int getSpotNumber() {
        return spotId;
    }
}
