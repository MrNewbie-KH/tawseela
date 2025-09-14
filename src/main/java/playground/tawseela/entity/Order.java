package playground.tawseela.entity;

import playground.tawseela.entity.enums.OrderStatus;
import playground.tawseela.entity.enums.OrderType;
import playground.tawseela.entity.enums.VehicleType;

import java.sql.Timestamp;

public class Order {
    Long id;
    OrderType orderType;
    String pickupLocation;
    String dropoffLocation;
    User customer;
    Double deliveryPrice;
    OrderStatus orderStatus;
    VehicleType vehicleTypeRequested;
    Double totalPrice;
    String OTP;
    Timestamp createdAt;
    Timestamp updatedAt;
    Double durationExpected;
    Double distanceExpected;
    Double weightInKG;
    String title;
    String description;

}
