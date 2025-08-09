package com.example.demo.dao;

import org.seasar.doma.Dao;
import org.seasar.doma.Select;
import org.seasar.doma.boot.ConfigAutowireable;

import com.example.demo.entity.AtlasEntity;

@Dao
@ConfigAutowireable
public interface  AtlasDao {
 // ユーザー名とパスワードで1件検索
    @Select
    AtlasEntity load();

}
