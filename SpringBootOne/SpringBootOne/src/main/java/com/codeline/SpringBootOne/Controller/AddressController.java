package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.RequestObjects.AddressCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.AddressUpdateRequest;
import com.codeline.SpringBootOne.ResponseObjects.AddressCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.AddressUpdateResponse;
import com.codeline.SpringBootOne.Service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Address")
public class AddressController {
    @Autowired
    AddressService addressService;

    @PostMapping("/create")
    public AddressCreateResponse create(@RequestBody AddressCreateRequest requestObj) throws Exception{
        AddressCreateRequest.validCreateAddressRequest(requestObj);
        return addressService.saveAddress(requestObj);
    }


    @PutMapping("/update")
    public AddressUpdateResponse updateAddress(@RequestBody AddressUpdateRequest updateObjFromUser) throws Exception {
        AddressUpdateRequest.validUpdateAddressRequest(updateObjFromUser);
        return addressService.updateAddress(updateObjFromUser);
    }


}
