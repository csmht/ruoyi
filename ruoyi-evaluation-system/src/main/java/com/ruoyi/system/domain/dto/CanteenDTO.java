package com.ruoyi.system.domain.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * @author CJJ
 * @create 2022-08-10 11:09
 */
@Data
public class CanteenDTO {

    /** id */
    private String id;

    /** 饭堂名称 */
    private String canteenName;

}
