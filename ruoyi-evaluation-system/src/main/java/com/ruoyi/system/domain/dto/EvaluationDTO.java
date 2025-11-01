package com.ruoyi.system.domain.dto;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-11 14:34
 */
@Data
public class EvaluationDTO {

    /** id */
    private String id;

    /** 总体评价 */
    private Double score;

    /**意见建议*/
    private String advice;

    /** 联系电话 */
    private String phone;

    /** 问卷编号 */
    private String questionnaireNum;

    /** 具体选项 */
    List<QuestionRecordDTO> questionRecord;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;



}
