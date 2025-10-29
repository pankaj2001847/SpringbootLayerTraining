package com.training.database;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
public class UserDetail {
    Map<String,String> userDetail = new HashMap<>();

    public void addUserDetail(String key, String value) {
        userDetail.put(key, value);
    }

    public Map<String,String>  getUserDetail() {
        return userDetail;
    }

}
