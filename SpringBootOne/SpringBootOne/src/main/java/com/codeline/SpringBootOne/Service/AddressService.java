package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.*;
import com.codeline.SpringBootOne.Repositories.AddressRepository;
import com.codeline.SpringBootOne.RequestObjects.AddressCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.AddressUpdateRequest;
import com.codeline.SpringBootOne.ResponseObjects.AddressCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.AddressUpdateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AddressService {
    @Autowired
    AddressRepository addressRepository;


    public AddressUpdateResponse updateAddress(AddressUpdateRequest request) throws Exception {
        Address existingAddress = addressRepository.getAddressById(request.getId());


        if (existingAddress==null) {
            throw new Exception("BAD REQUEST");
        }
            existingAddress.setHouseNumber(request.getHouseNumber());
            existingAddress.setStreet(request.getStreet());
            existingAddress.setCity(request.getCity());
            existingAddress.setStateOrProvince(request.getStateOrProvince());
            existingAddress.setCountry(request.getCountry());
            existingAddress.setPostalCode(request.getPostalCode());
            existingAddress.setUpdatedDate(new Date());
            return AddressUpdateResponse.convertToAddressResponse(addressRepository.save(existingAddress));

        }


        public AddressCreateResponse saveAddress(AddressCreateRequest request){
            Address address = AddressCreateRequest.convertToAddress(request);
            address.setCreatedDate(new Date());
            address.setIsActive(Boolean.TRUE);

            return AddressCreateResponse.convertToAddressResponse(addressRepository.save(address));
        }
}
