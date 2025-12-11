package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.Shop;
import java.util.List;

public interface ShopMapper {
    int deleteByPrimaryKey(Long id);

    int insert(Shop row);

    Shop selectByPrimaryKey(Long id);

    List<Shop> selectAll();

    int updateByPrimaryKey(Shop row);
}