package com.heima.wemedia.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.heima.model.wemedia.dtos.WmNewsPageReqDto;
import com.heima.model.wemedia.pojos.WmNews;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface WmNewsMapper  extends BaseMapper<WmNews> {

    IPage<WmNews> findPage(
            IPage<WmNews> page,
            @Param("dto") WmNewsPageReqDto dto,
            @Param("userId") Integer userId
    );
}
