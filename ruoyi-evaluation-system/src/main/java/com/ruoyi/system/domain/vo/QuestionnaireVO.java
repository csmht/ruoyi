package com.ruoyi.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import jdk.internal.dynalink.linker.LinkerServices;
import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-10 16:57
 */
@Data
public class QuestionnaireVO {


    /** 总体评价 */
    private Double score;

    /** 联系电话 */
    private String phone;

    /** 意见建议 */
    private String advice;

    /** 问卷编号 */
    private String questionnaireNum;

    /** 饭堂id  */
    private String canteenId;

    /** 选项    */
    private List<QuestionRecordVO> questionRecord;

}
