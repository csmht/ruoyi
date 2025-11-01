package com.ruoyi.system.common;

import lombok.Data;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-28 1:24
 */
@Data
public class MyPage<T>{


    private Integer pageNum;
    private Integer pageSize;
    private Long total;

    private List<T> rows;

}
