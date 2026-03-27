package com.SGIC.apisample;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/sample")
public class RestApi {

    @GetMapping("/get")
    public ResponseEntity<String> get() {
        return new ResponseEntity<>("Hello Abi", HttpStatus.OK);
    }




}
