package com.ruoyi.system.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * @author CJJ
 * @create 2022-08-30 23:41
 */
@Data
public class CanteenNameVO {

    /** id */
    private String id;

    /** 新饭堂名称 */
    private String newCanteenName;

}
