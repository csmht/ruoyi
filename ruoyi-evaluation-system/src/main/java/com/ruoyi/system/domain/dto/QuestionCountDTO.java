package com.ruoyi.system.domain.dto;

import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-20 15:13
 */
@Data
public class QuestionCountDTO {

    /**问题id*/
    private String questionId;

    /**问题描述*/
    private String questionDescription;

    /**选项*/
    private List<OptionsCountDTO> optionsCounts;

}
