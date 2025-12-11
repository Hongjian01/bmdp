package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.Blog;
import java.util.List;

public interface BlogMapper {
    int deleteByPrimaryKey(Long id);

    int insert(Blog row);

    Blog selectByPrimaryKey(Long id);

    List<Blog> selectAll();

    int updateByPrimaryKey(Blog row);
}