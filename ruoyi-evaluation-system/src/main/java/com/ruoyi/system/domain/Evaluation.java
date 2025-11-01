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
 * @create 2022-08-09 0:42
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evaluation {

    /** id */
    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    /** 总体评价 */
    @TableField("score")
    private Double score;

    /** 联系电话 */
    @TableField("phone")
    private String phone;

    /** 意见建议 */
    @TableField("advice")
    private String advice;

    /** 问卷编号 */
    @TableField("questionnaire_num")
    private String questionnaireNum;

    /** 饭堂id */
    @TableField("canteen_id")
    private String canteenId;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
