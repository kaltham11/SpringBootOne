package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.PhoneNumber;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

public class PhoneNumberCreateResponse {
    private Integer phoneNumberId;
    private String phoneNumber;
    private String countryCode;
    private Boolean isLandLine;
    private Integer phoneStudentId;

    public static PhoneNumberCreateResponse convertToPhoneNumberResponse(PhoneNumber entity) {
        return PhoneNumberCreateResponse.builder().
                phoneNumberId(entity.getId())
                .phoneNumber(entity.getNumber())
                .countryCode(entity.getCountryCode())
                .isLandLine(entity.getIsLandLine())
                .phoneStudentId(entity.getStudent().getId()).build();
    }


}
