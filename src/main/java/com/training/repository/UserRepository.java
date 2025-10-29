package com.training.repository;

import com.training.database.User;
import com.training.database.UserDetail;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserRepository {
    UserDetail userDetail;

    public UserRepository(UserDetail userDetail) {
        this.userDetail = userDetail;
    }
    public void AddRepository(String key, User value) {
        userDetail.addUserDetail(key, value);
    }

    public Map<String,User> GetRepository() {
        return userDetail.getUserDetail();
    }


}
