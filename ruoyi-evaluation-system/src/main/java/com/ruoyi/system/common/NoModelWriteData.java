package com.ruoyi.system.common;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author CJJ
 * @create 2022-08-20 20:49
 */
@Data
public class NoModelWriteData {
    /**表头数组*/
    private List<String> headMap;
    /**对应数据字段数组*/
    private List<String> dataStrMap;
    /**数据集合*/
    private List<Map<String, Object>> dataList;
}
