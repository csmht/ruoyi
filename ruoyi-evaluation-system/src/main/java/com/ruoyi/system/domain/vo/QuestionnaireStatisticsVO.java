package com.ruoyi.system.domain.vo;

import lombok.Data;

import java.util.Date;

/**
 * @author CJJ
 * @create 2022-08-11 17:40
 */
@Data
public class QuestionnaireStatisticsVO {

    /**问卷编号*/
    private String questionnaireNum;
    /**饭堂id*/
    private String canteenId;
    /**开始时间*/
    private Date startTime;
    /**结束时间*/
    private Date endTime;

}
