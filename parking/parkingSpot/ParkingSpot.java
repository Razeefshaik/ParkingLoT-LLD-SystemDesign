package parking.parkingSpot;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public interface ParkingSpot {

     boolean isAvailable();
     void occupy(Vehicle vehicle);
     void vacate(Vehicle vehicle);

     VehicleSize getSpotSize();
     int getSpotNumber();
}
