package com.SGIC.apisample;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Appconfiguration {
    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private  String version;

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getdetails() {
        return "App Name: " + appName + ", Version: " + version;
    }
}
