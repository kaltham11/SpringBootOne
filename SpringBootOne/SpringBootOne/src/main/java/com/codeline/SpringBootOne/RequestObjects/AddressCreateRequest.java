package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Address;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressCreateRequest {
    private Integer id;
    private String houseNumber;
    private String street;
    private String city;
    private String stateOrProvince;
    private String country;
    private String postalCode;
    private Integer studentId;

    public static Address convertToAddress(AddressCreateRequest request) {
        Address address = new Address();
        address.setHouseNumber(request.getHouseNumber());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setStateOrProvince(request.getStateOrProvince());
        address.setCountry(request.getCountry());
        address.setPostalCode(request.getPostalCode());
        return address;
    }

    public static void validCreateAddressRequest(AddressCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getHouseNumber()) || request.getHouseNumber().isEmpty()|| request.getHouseNumber().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_HOUSE_NUMBER_NOT_VALID);
        } else if (HelperUtils.isNull(request.getStreet()) || request.getStreet().isEmpty() || request.getStreet().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_STREET_NAME_NOT_VALID);
        } else if (HelperUtils.isNull(request.getCity()) || request.getCity().isEmpty() || request.getCity().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_CITY_NAME_NOT_VALID);
        }else if (HelperUtils.isNull(request.getStateOrProvince()) || request.getStateOrProvince().isEmpty() || request.getStateOrProvince().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_PROVINCE_NAME_NOT_VALID);
        }else if (HelperUtils.isNull(request.getCountry()) || request.getCountry().isEmpty() || request.getCountry().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_COUNTRY_NAME_NOT_VALID);
        }else if (HelperUtils.isNull(request.getPostalCode()) || request.getPostalCode().isEmpty() || request.getPostalCode().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_POSTAL_CODE_NOT_VALID);
        } else if (HelperUtils.isNull(request.getStudentId()) || request.getStudentId() <= 0) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_STUDENT_ID_NOT_VALID);
        }else if (HelperUtils.isNull(request.getId()) || request.getId() <= 0) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_ADDRESS_ID_NOT_VALID);
        }
    }

}
