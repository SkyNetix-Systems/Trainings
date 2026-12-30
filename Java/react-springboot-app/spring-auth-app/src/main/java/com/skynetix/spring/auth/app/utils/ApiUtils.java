package com.skynetix.spring.auth.app.utils;
import org.springframework.http.ResponseEntity;

public class ApiUtils {

    public static ResponseEntity<ResponseBody> apiResponse(ResponseBody responseBody){

        return ResponseEntity.status(responseBody.getStatusCode()).body(responseBody);

    }

}
