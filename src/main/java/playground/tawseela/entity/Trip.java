package playground.tawseela.entity;

import playground.tawseela.entity.enums.PaymentMethod;
import playground.tawseela.entity.enums.TripStatus;
import playground.tawseela.entity.enums.VehicleType;

import java.sql.Timestamp;

public class Trip {
    Long id;
    Order order;
    RiderProfile riderProfile;
    Vehicle vehicle;
    Timestamp startTime;
    Timestamp endTime;
    String OTP;
    TripStatus tripStatus;
    Double totalPrice;
    Double deliveryPrice;
    PaymentMethod paymentMethod;
    Double timeToDeliver;
    Double distance;
    VehicleType vehicleType;

}
