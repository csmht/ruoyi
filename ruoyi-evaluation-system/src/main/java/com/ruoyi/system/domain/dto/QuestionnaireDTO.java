package com.ruoyi.system.domain.dto;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.Objects;

/**
 * @author CJJ
 * @create 2022-08-11 13:19
 */
@Data
public class QuestionnaireDTO {

    /** id */
    private String id;

    /** 问卷编号 */
    private String questionnaireNum;

    /**问卷名*/
    private String questionnaireName;

    /**状态1-正在使用 2-非正在使用*/
    private String status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}
