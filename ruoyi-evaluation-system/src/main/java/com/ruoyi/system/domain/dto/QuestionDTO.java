package com.ruoyi.system.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.system.domain.Options;
import com.ruoyi.system.domain.vo.OptionsVO;
import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 13:14
 */
@Data
public class QuestionDTO {

    /** id */
    private String id;

    /** 问卷编号 */
    private String questionnaireNum;

    /** 问题序号 */
    private Integer questionNum;

    /** 问题描述 */
    private String questionDescription;

    /**  选项   */
    private List<Options> options;

}
