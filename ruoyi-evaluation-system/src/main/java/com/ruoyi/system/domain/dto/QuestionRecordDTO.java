package com.ruoyi.system.domain.dto;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * @author CJJ
 * @create 2022-08-11 15:06
 */
@Data
public class QuestionRecordDTO {

    /** id */
    private String id;

    /** 问题id */
    @TableField("question_id")
    private String questionId;

    /**问题描述*/
    @TableField("question_description")
    private String questionDescription;

    /** 选项 */
    private Integer options;

    /** 选项内容 */
    @TableField("options_description")
    private String optionsDescription;


}
