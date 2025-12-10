package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.PhoneNumber;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhoneNumberCreateRequest {
    private String number;
    private String countryCode;
    private Boolean isLandLine;
    private Integer studentId;

    public static PhoneNumber convertToPhoneNumber(PhoneNumberCreateRequest request) {
        PhoneNumber phoneNumber = new PhoneNumber();
        phoneNumber.setNumber(request.getNumber());
        phoneNumber.setCountryCode(request.getCountryCode());
        phoneNumber.setIsLandLine(request.getIsLandLine());
        return phoneNumber;
    }

    public static void validCreatePhoneNumberRequest(PhoneNumberCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getNumber()) || request.getNumber().isEmpty() || request.getNumber().isBlank() ) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_NUMBER_NOT_VALID);
        } else if (HelperUtils.isNull(request.getCountryCode()) || request.getCountryCode().isEmpty()|| request.getCountryCode().isBlank() ) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_COUNTRY_CODE_NOT_VALID);
        } else if (HelperUtils.isNull(request.getIsLandLine())) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_IS_LANDLINE_NOT_VALID);
        } else if (HelperUtils.isNull(request.getStudentId()) || request.getStudentId() <= 0) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_STUDENT_ID_NOT_VALID);
        }
    }
}
