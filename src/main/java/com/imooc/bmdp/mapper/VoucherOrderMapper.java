package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.VoucherOrder;
import java.util.List;

public interface VoucherOrderMapper {
    int deleteByPrimaryKey(Long id);

    int insert(VoucherOrder row);

    VoucherOrder selectByPrimaryKey(Long id);

    List<VoucherOrder> selectAll();

    int updateByPrimaryKey(VoucherOrder row);
}