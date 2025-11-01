package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:47
 */
@Mapper
public interface QuestionMapper extends EasyBaseMapper<Question> {


    List<Question> selectQuestionnaire();

}
