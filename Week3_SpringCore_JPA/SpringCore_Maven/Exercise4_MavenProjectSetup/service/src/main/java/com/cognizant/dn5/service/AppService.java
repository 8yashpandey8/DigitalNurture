package com.cognizant.dn5.service;

import com.cognizant.dn5.common.AppConstants;

public class AppService {
    public String getInfo() {
        return AppConstants.APP_NAME + " v" + AppConstants.VERSION;
    }
}
