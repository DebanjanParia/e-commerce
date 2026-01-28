package com.furniture.user.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "address_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AddressEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "street_no")
    int streetNo;

    @Column(name = "street_name")
    String streetName;

    @Column(name = "village_or_town")
    String villageOrTown;

    @Column(name = "post_office", nullable = false)
    String postOffice;

    @Column(name = "police_station")
    String policeStation;

    @Column(name = "district")
    String district;

    @Column(name = "state", nullable = false)
    String state;

    @Column(name = "pinCode", nullable = false)
    long pinCode;

}
