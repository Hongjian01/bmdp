package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.UserInfo;
import java.util.List;

public interface UserInfoMapper {
    int deleteByPrimaryKey(Long userId);

    int insert(UserInfo row);

    UserInfo selectByPrimaryKey(Long userId);

    List<UserInfo> selectAll();

    int updateByPrimaryKey(UserInfo row);
}