package org.example.studentmanagementandacademicrecordsystemapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
public class Address {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String houseNo;
    private String buildingNo;
    private String lane;
    private String street;
    private String landmark;
    private String area;
    private String city;
    private String pincode;
    private String state;
    private String country;

    public Address(String houseNo,
                   String buildingNo,
                   String lane,
                   String street,
                   String landmark,
                   String area,
                   String city,
                   String pincode,
                   String state,
                   String country) {
        this.houseNo = houseNo;
        this.buildingNo = buildingNo;
        this.lane = lane;
        this.street = street;
        this.landmark = landmark;
        this.area = area;
        this.city = city;
        this.pincode = pincode;
        this.state = state;
        this.country = country;
    }



}
