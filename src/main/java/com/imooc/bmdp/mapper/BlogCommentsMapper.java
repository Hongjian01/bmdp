package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.BlogComments;
import java.util.List;

public interface BlogCommentsMapper {
    int deleteByPrimaryKey(Long id);

    int insert(BlogComments row);

    BlogComments selectByPrimaryKey(Long id);

    List<BlogComments> selectAll();

    int updateByPrimaryKey(BlogComments row);
}