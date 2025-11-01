package com.ruoyi.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.system.domain.Options;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:51
 */
public interface OptionsService extends IService<Options> {

    /**
     * 根据问题id批量删除选项
     * @param ids
     * @return
     */
    boolean removeByQuestionsIds(List<String> ids);
}
