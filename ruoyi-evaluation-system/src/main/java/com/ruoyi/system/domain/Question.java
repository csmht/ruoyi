package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author CJJ
 * @create 2022-08-09 0:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Question {

    /** id */
    @TableId
    private String id;

    /** 问卷编号 */
    @TableField("questionnaire_num")
    private String questionnaireNum;

    /** 问题序号 */
    @TableField("question_num")
    private Integer questionNum;

    /**问卷名*/
    @TableField("questionnaire_name")
    private String questionnaireName;

    /** 问题描述 */
    @TableField("question_description")
    private String questionDescription;

    /**状态1-正在使用 2-非正在使用*/
    @TableField("status")
    private Integer status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
