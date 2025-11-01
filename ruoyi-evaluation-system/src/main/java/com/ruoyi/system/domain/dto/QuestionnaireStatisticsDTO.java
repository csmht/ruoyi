package com.ruoyi.system.domain.dto;

import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-20 15:10
 */
@Data
public class QuestionnaireStatisticsDTO {

    /** 问卷编号 */
    private String questionnaireNum;

    /**饭堂id*/
    private String canteenId;

    /** 评价人数 */
    private Integer headcount;

    /** 平均分 */
    private Double averSource;

    /** 问题统计 */
    private List<QuestionCountDTO> questionCounts;
}
