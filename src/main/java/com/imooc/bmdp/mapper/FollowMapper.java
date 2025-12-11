package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.Follow;
import java.util.List;

public interface FollowMapper {
    int deleteByPrimaryKey(Long id);

    int insert(Follow row);

    Follow selectByPrimaryKey(Long id);

    List<Follow> selectAll();

    int updateByPrimaryKey(Follow row);
}