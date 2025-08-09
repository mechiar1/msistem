package com.example.demo.dao;

import org.seasar.doma.Dao;
import org.seasar.doma.Update;
import org.seasar.doma.boot.ConfigAutowireable;

import com.example.demo.entity.AtlasEntity;

@Dao
@ConfigAutowireable
public interface  AtlasDataDao {
 // ユーザー名とパスワードで1件検索
    @Update(sqlFile = true)
    int tourokuData(AtlasEntity entity);
    
    @Update(sqlFile = true)
    int tourokuDataTemp(AtlasEntity entity);

}
