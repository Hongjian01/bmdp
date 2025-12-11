package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.ShopType;
import java.util.List;

public interface ShopTypeMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ShopType row);

    ShopType selectByPrimaryKey(Long id);

    List<ShopType> selectAll();

    int updateByPrimaryKey(ShopType row);
}