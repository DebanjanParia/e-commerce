package com.furniture.user.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Address {
    int streetNo;
    String streetName;
    String villageOrTown;
    String postOffice;
    String policeStation;
    String district;
    String state;
    long pinCode;

}
