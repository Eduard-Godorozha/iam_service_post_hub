package com.eduard.iam_service_post_hub.utils;

import com.eduard.iam_service_post_hub.model.constants.ApiConstants;

public class ApiUtils {

    public static String getMethodName() {
        try{
            return Thread.currentThread().getStackTrace()[2].getMethodName();
        } catch(Exception cause){
            return ApiConstants.UNDEFINED;
        }
    }

}
