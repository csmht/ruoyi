package com.ruoyi.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.Question;
import com.ruoyi.system.domain.dto.QuestionnaireDTO;
import com.ruoyi.system.domain.vo.QuestionRecordVO;
import com.ruoyi.system.domain.vo.QuestionVO;
import com.ruoyi.system.domain.vo.QuestionnaireVO;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:52
 */
public interface QuestionService extends IService<Question> {

    /**
     * 创建问卷
     * @param questionnaire
     * @return
     */
    R createQuestionnaire(List<QuestionVO> questionnaire);

    /**
     * 根据问卷编号获取问卷
     * @param code
     * @return
     */
    R getQuestionnaireByCode(String code);

    /**
     * 根据问卷编号启用问卷
     * @param code
     * @return
     */
    R setQuestionnaireStatusActiveByCode(String code);


    /**
     * 获取所有问卷
     * @return
     */
    MyPage<QuestionnaireDTO> getAllQuestionnaire();

    /**
     * 获取问卷
     * @return
     */
    R getQuestionnaire();

    /**
     * 获取问卷问题集合
     * @param code
     * @return
     */
    List<Question> getQuestionnaireList(String code);


}
