package com.training.repository;

import com.training.database.UserDetail;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    UserDetail userDetail;

    public UserRepository(UserDetail userDetail) {
        this.userDetail = userDetail;
    }
    public void AddRepository(String key, String value) {
        userDetail.addUserDetail(key, value);
    }

    public void GetRepository() {
        userDetail.getUserDetail();
    }


}
