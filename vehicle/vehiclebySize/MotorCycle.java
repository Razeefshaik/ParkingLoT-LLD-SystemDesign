package vehicle.vehiclebySize;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class MotorCycle implements Vehicle {

    private final String LicenceNumber;
    //private VehicleSize size;

    public MotorCycle(String LicenceNumber){
        this.LicenceNumber= LicenceNumber;
    }
    @Override
    public String getLicencePlate() {
        return LicenceNumber;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.SMALL;
    }
}
