package com.ruoyi.system.domain.dto;

import lombok.Data;

/**
 * @author CJJ
 * @create 2022-08-20 15:13
 */
@Data
public class OptionsCountDTO {


    /**选项序号*/
    private Integer options;
    /**选项描述*/
    private String description;
    /** 评价人数 */
    private Integer headcount;

}
