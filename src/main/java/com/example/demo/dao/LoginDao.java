package com.example.demo.dao;

import org.seasar.doma.Dao;
import org.seasar.doma.Select;
import org.seasar.doma.boot.ConfigAutowireable;

import com.example.demo.entity.LoginEntity;

@Dao
@ConfigAutowireable
public interface  LoginDao {
 // ユーザー名とパスワードで1件検索
    @Select
    LoginEntity findByUsernameAndPassword(String username, String password);

}
