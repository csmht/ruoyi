package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.Evaluation;
import com.ruoyi.system.domain.dto.QuestionnaireRecordExportDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:46
 */
@Mapper
public interface EvaluationMapper extends EasyBaseMapper<Evaluation> {


    /**
     * 获取导出记录
     * @param code
     * @param canteenId
     * @return
     */
    List<QuestionnaireRecordExportDTO> getQuestionnaireRecords(@Param("code") String code, @Param("canteenId") String canteenId);
}
