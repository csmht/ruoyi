package com.ruoyi.system.domain.vo;

import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-08 15:26
 */
@Data
public class QuestionVO {

    /** 问题序号 */
    private Integer questionNum;

    /** 问题描述 */
    private String questionDescription;

    /** 问卷名 */
    private String questionnaireName;

    /**  选项  */
    private List<OptionsVO> options;

}
