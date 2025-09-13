package playground.tawseela.entity;

import playground.tawseela.entity.enums.AccountStatus;
import playground.tawseela.entity.enums.Role;

import java.sql.Timestamp;
import java.time.LocalDate;

public class User {
    Long id;
    String name;
    String email;
    String password;
    String phone;
    String profilePicture;
    AccountStatus status;
    Role role;
    Timestamp created_at;
    Timestamp updated_at;
    LocalDate dateOfBirth;
    RiderProfile riderProfile;
}
