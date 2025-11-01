package com.ruoyi.system.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.system.common.NoModelWriteData;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author CJJ
 * @create 2022-08-20 20:41
 */
public class EasyExcelUtils {

    public void write(NoModelWriteData data, HttpServletResponse response) throws IOException {

        try {
            response.setContentType("application/vnd.ms-excel");

            response.setCharacterEncoding("utf-8");
            // 这里URLEncoder.encode可以防止中文乱码
            String fileName = URLEncoder.encode(String.valueOf(System.currentTimeMillis()), "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            // 这里需要设置不关闭流
            EasyExcel.write(response.getOutputStream())
                    .head(head(data.getHeadMap()))
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet("sheet1")
                    .doWrite(dataList(data.getDataList(), data.getDataStrMap()));
        } catch (Exception e) {
            // 重置response
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            Map<String, String> map = new HashMap<>();
            map.put("status", "failure");
            map.put("message", "下载文件失败" + e.getMessage());
            response.getWriter().println(JSON.toJSONString(map));
        }
    }


    //设置表头
    private List<List<String>> head(List<String> headMap) {
        List<List<String>> list = new ArrayList<>();

        for (String head : headMap) {
            List<String> headList = new ArrayList<>();
            headList.add(head);
            list.add(headList);
        }
        return list;
    }

    //设置导出的数据内容
    private List<List<Object>> dataList(List<Map<String, Object>> dataList, List<String> dataStrMap) {

        List<List<Object>> list = new ArrayList<>();
        for (Map<String, Object> map : dataList) {

            List<Object> data = new ArrayList<>();
            for (String s : dataStrMap) {
                data.add(map.get(s));
            }
            list.add(data);
        }
        return list;
    }

}
