package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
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
 * @create 2022-08-09 0:44
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionRecord {
    /** id */
    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    /** 问题id */
    @Excel(name = "问题id")
    @TableField("question_id")
    private String questionId;

    /** 选项 */
    @TableField("options")
    private Integer options;

    /** 评价表id */
    @TableField("evaluation_id")
    private String evaluationId;

    /** 问卷编号 */
    @TableField("questionnaire_num")
    private String questionnaireNum;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
