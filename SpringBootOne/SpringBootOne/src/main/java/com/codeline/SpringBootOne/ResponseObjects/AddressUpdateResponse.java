package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressUpdateResponse {
    //private Integer addressId;
    private String houseNumber;
    private String street;
    private String city;
    private String stateOrProvince;
    private String country;
    private String postalCode;


    public static AddressUpdateResponse convertToAddressResponse(Address entity) {
        return AddressUpdateResponse.builder()
                //.addressId(entity.getId())
                .houseNumber(entity.getHouseNumber())
                .street(entity.getStreet())
                .city(entity.getCity())
                .stateOrProvince(entity.getStateOrProvince())
                .country(entity.getCountry())
                .postalCode(entity.getPostalCode())
                .build();

    }
}
