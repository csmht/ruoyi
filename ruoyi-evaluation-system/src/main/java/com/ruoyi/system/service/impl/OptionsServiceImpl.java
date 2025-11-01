package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.system.domain.Options;
import com.ruoyi.system.mapper.OptionsMapper;
import com.ruoyi.system.service.OptionsService;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 0:54
 */
@Service
public class OptionsServiceImpl extends ServiceImpl<OptionsMapper, Options> implements OptionsService {

    @Autowired
    private OptionsMapper optionsMapper;

    @Override
    public boolean removeByQuestionsIds(List<String> ids) {

        int i = optionsMapper.deleteByQuestionIds(ids);
        return i >= 0;

    }
}
