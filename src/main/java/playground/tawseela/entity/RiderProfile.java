package playground.tawseela.entity;

import playground.tawseela.entity.enums.RiderStatus;
import playground.tawseela.entity.enums.VehicleType;


public class RiderProfile {
    Long id;
    RiderStatus status;
    Integer rating;
    Long earningBalance;
//    updated everytime i log to the system to use my account
    VehicleType vehicle;
    MotorRiderProfile motorRiderProfile;


}
