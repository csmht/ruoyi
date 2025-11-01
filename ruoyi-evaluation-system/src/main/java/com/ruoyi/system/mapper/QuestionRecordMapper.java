package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.QuestionRecord;
import com.ruoyi.system.domain.dto.QuestionRecordDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:48
 */
@Mapper
public interface QuestionRecordMapper extends EasyBaseMapper<QuestionRecord> {

    /**
     * 根据评价表id和问卷编号获取问卷选项记录
     * @param id
     * @param code
     * @return
     */
    List<QuestionRecordDTO> getQuestionRecordByEid(@Param("id") String id, @Param("code") String code);
}

