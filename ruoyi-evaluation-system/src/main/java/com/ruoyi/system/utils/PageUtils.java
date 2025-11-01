package com.ruoyi.system.utils;

import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.page.TableSupport;
import com.ruoyi.system.common.MyPage;


/**
 * @author CJJ
 * @create 2022-08-28 1:31
 */
public class PageUtils<T> {

    /**
     * 设置请求分页数据
     */
    public MyPage<T> startPage()
    {
        PageDomain pageDomain = TableSupport.buildPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();

        MyPage<T> page = new MyPage<>();
        page.setPageNum(pageNum);
        page.setPageSize(pageSize);

        return page;
    }

    public static TableDataInfo getDataTable(MyPage<?> page)
    {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(page.getRows());
        rspData.setTotal(page.getTotal());
        return rspData;
    }

}
