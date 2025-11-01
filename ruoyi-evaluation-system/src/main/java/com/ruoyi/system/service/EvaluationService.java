package com.ruoyi.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.Evaluation;
import com.ruoyi.system.domain.dto.EvaluationDTO;
import com.ruoyi.system.domain.vo.QuestionnaireRecordExportVO;
import com.ruoyi.system.domain.vo.QuestionnaireStatisticsVO;
import com.ruoyi.system.domain.vo.QuestionnaireVO;

import javax.servlet.http.HttpServletResponse;

/**
 * @author CJJ
 * @create 2022-08-09 0:51
 */
public interface EvaluationService extends IService<Evaluation> {

    /**
     * 创建问卷记录
     * @param questionnaireRecord
     * @return
     */
    R createQuestionnaireRecord(QuestionnaireVO questionnaireRecord);

    /**
     * 获取所有问卷记录
     * @return
     * @param code
     * @param canteenId
     */
    MyPage<EvaluationDTO> getQuestionnaireRecordList(String code, String canteenId);

    /**
     * 获取问卷统计
     * @param questionnaireStatistics
     * @return
     */
    R getQuestionnaireStatistics(QuestionnaireStatisticsVO questionnaireStatistics);

    /**
     * 批量导出问卷记录
     * @param exportVO
     * @param response
     */
    void exportQuestionnaireRecords(QuestionnaireRecordExportVO exportVO, HttpServletResponse response);

}
