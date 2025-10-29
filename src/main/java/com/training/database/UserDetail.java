package com.training.database;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
public class UserDetail {
    Map<String,User> userDetail;

//    public UserDetail(Map<String, User> userDetail) {
//        this.userDetail = userDetail;
//    }

        public UserDetail() {
        this.userDetail = new HashMap<>();
    }

    public void addUserDetail(String key, User value) {
        userDetail.put(key, value);
    }

    public Map<String,User>  getUserDetail() {
        return userDetail;
    }

}
