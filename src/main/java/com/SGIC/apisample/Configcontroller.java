package com.SGIC.apisample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Configcontroller {
    @Autowired
    private  Appconfiguration appconfiguration;

    @GetMapping("/config")
    public String getConfig() {
        return appconfiguration.getdetails();
    }


}
