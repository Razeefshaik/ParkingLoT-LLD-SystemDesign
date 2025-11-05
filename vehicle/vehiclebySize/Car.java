package vehicle.vehiclebySize;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class Car implements Vehicle {

    private final String LicenceNumber;


    public Car(String LicenceNumber){
        this.LicenceNumber= LicenceNumber;
    }
    @Override
    public String getLicencePlate() {
        return LicenceNumber;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.MEDIUM;
    }
}
