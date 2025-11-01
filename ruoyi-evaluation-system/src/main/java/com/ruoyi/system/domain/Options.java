package com.ruoyi.system.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ruoyi.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.xml.ws.soap.Addressing;
import java.util.Date;

/**
 * @author CJJ
 * @create 2022-08-09 0:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Options {

    /** id */
    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    /** 问题id */
    @TableField("question_id")
    private String questionId;

    /** 选项描述 */
    @TableField("options_description")
    private String optionsDescription;

    /** 选项序号 */
    @TableField("options_num")
    private Integer optionsNum;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time",fill = FieldFill.INSERT)
    @JsonIgnore
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time",fill = FieldFill.INSERT_UPDATE)
    @JsonIgnore
    private Date updateTime;

}
