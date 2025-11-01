package com.ruoyi.system.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.util.Date;

/**
 * @author CJJ
 * @create 2022-08-21 12:42
 */
@Data
public class QuestionnaireRecordExportDTO {

    private String id;
    private Double score;
    @TableField("canteen_name")
    private String canteenName;
    private String phone;
    private String advice;
    @TableField("questionnaire_num")
    private String questionnaireNum;
    @TableField("create_time")
    private Date createTime;
    @TableField("question_id")
    private String questionId;
    @TableField("options_description")
    private String optionsDescription;

}
