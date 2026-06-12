package org.database;

import org.entity.UserLoginInfo;

public interface UserQuery {
    public UserLoginInfo queryUser(String no,String pwd);
}
