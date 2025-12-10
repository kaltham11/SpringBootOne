package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Address;
import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Mark;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressCreateResponse {
    private Integer addressId;
    private String houseNumber;
    private String street;
    private String city;
    private String stateOrProvince;
    private String country;
    private String postalCode;
    private Integer studentId;

    public static AddressCreateResponse convertToAddressResponse(Address entity) {
        return AddressCreateResponse.builder()
                .addressId(entity.getId())
                .houseNumber(entity.getHouseNumber())
                .street(entity.getStreet())
                .city(entity.getCity())
                .stateOrProvince(entity.getStateOrProvince())
                .country(entity.getCountry())
                .postalCode(entity.getPostalCode())
                .studentId(entity.getStudent().getId()).build();

    }
}
