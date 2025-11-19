package com.eya.gatewayserver.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class FallBackController {

    @RequestMapping ("/contactAdmin")
    public ResponseEntity <String> contactAdmin(){
        return new ResponseEntity<>("an error occurred please contact the adminstrator ", HttpStatus.SERVICE_UNAVAILABLE);
    }
}
