package com.imooc.bmdp.mapper;

import com.imooc.bmdp.entity.Voucher;
import java.util.List;

public interface VoucherMapper {
    int deleteByPrimaryKey(Long id);

    int insert(Voucher row);

    Voucher selectByPrimaryKey(Long id);

    List<Voucher> selectAll();

    int updateByPrimaryKey(Voucher row);
}