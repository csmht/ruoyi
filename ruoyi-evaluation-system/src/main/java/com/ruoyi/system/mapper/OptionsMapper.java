package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.Options;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:46
 */
@Mapper
public interface OptionsMapper extends EasyBaseMapper<Options> {
    int deleteByQuestionIds(@Param("idList") List<String> idList);
}
