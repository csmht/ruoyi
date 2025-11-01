package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.Evaluation;
import com.ruoyi.system.domain.Options;
import com.ruoyi.system.domain.Question;
import com.ruoyi.system.domain.QuestionRecord;
import com.ruoyi.system.domain.dto.EvaluationDTO;
import com.ruoyi.system.domain.dto.QuestionDTO;
import com.ruoyi.system.domain.dto.QuestionnaireDTO;
import com.ruoyi.system.domain.vo.QuestionRecordVO;
import com.ruoyi.system.domain.vo.QuestionVO;
import com.ruoyi.system.domain.vo.QuestionnaireVO;
import com.ruoyi.system.mapper.OptionsMapper;
import com.ruoyi.system.mapper.QuestionMapper;
import com.ruoyi.system.service.QuestionService;
import com.ruoyi.system.utils.PageUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * @author CJJ
 * @create 2022-08-09 0:56
 */
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService {


    @Autowired
    private QuestionMapper questionMapper;
    @Autowired
    private OptionsMapper optionsMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R createQuestionnaire(List<QuestionVO> questionnaire) {

        //问卷编号
        String serialNum = UUID.randomUUID().toString().replace("-", "");

        List<Question> questions = new ArrayList<>();
        List<Options> options = new ArrayList<>();

        questionnaire.forEach(question -> {

            //问题
            Question q = new Question();
            String id = UUID.randomUUID().toString().replace("-", "");
            //设置问卷编号
            q.setQuestionnaireNum(serialNum);
            //设置id
            q.setId(id);
            //设置问卷状态
            q.setStatus(0);
            //将问题描述和问卷编号放到实体类
            BeanUtils.copyProperties(question,q);
            //放入到questions集合中
            questions.add(q);

            //选项
            question.getOptions().forEach(o -> {

                Options option = new Options();
                option.setQuestionId(id);
                BeanUtils.copyProperties(o,option);
                options.add(option);

            });

        });

        if(questions.size() == 0 || options.size() == 0){
            return R.fail(HttpStatus.BAD_REQUEST,"问题或选项为空");
        }

        //保存问题
        questionMapper.insertBatchSomeColumn(questions);
        //保存选项
        optionsMapper.insertBatchSomeColumn(options);


        return R.ok();
    }

    @Override
    public R getQuestionnaireByCode(String code) {


        //根据问卷编号获取题目
        QueryWrapper<Question> questionQueryWrapper = new QueryWrapper<>();
        questionQueryWrapper.eq("questionnaire_num",code);
        questionQueryWrapper.orderByAsc("question_num");
        //获取该问卷的问题
        List<Question> questions = questionMapper.selectList(questionQueryWrapper);
        List<QuestionDTO> list = null;
        if(questions == null || questions.isEmpty()){
            return R.ok(list);
        }
        //遍历问题
         list = questions.stream().map(question -> {

            QuestionDTO questionDTO = new QuestionDTO();

            BeanUtils.copyProperties(question, questionDTO);
            //获取题目对应的选项
            List<Options> options = optionsMapper.selectList(new QueryWrapper<Options>().eq("question_id", question.getId()).orderByAsc("options_num"));
            questionDTO.setOptions(options);

            return questionDTO;
        }).collect(Collectors.toList());

        return R.ok(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R setQuestionnaireStatusActiveByCode(String code) {

        if(code == null ||"".equals(code)){
            return R.fail(400,"饭堂id为空");
        }
        //获取问卷
        List<Question> questions = questionMapper.selectList(new QueryWrapper<Question>().eq("questionnaire_num", code));

        if(questions != null){

            //问卷正在启用状态
            if(questions.get(0).getStatus().equals(1)){
                return R.fail(HttpStatus.BAD_REQUEST,"问卷已经是启用状态");
            }

            //修改正在启用的问卷状态为0
            questionMapper.update(null,new UpdateWrapper<Question>().set("status",0).eq("status",1));
            //修改问卷编号code的问卷的状态为1
            questionMapper.update(null,new UpdateWrapper<Question>().set("status",1).eq("questionnaire_num",code));

            return R.ok();

        }


        return R.fail(HttpStatus.BAD_REQUEST,"问卷不存在");
    }

    @Override
    public MyPage<QuestionnaireDTO> getAllQuestionnaire() {

        PageUtils<QuestionnaireDTO> pageUtils = new PageUtils<>();
        MyPage<QuestionnaireDTO> page = pageUtils.startPage();

        //页码
        int pageNum = ( page.getPageNum() - 1 ) * page.getPageSize();
        int pageSize = page.getPageSize();

        List<Question> questions = questionMapper.selectQuestionnaire();

        //设置总记录
        page.setTotal((long) questions.size());

        if(pageNum > questions.size()){
            page.setRows(null);
            return page;
        }

        //手动分页
        int toIndex = pageNum  + pageSize;
        if(pageNum  + pageSize > questions.size()){
            toIndex = questions.size();
        }

        questions = questions.subList(pageNum,toIndex);

        List<QuestionnaireDTO> list = questions.stream().map(question -> {

            QuestionnaireDTO questionnaire = new QuestionnaireDTO();

            BeanUtils.copyProperties(question, questionnaire);
            String status = question.getStatus().equals(0) ? "未启用" : "正在使用";
            questionnaire.setStatus(status);

            return questionnaire;
        }).collect(Collectors.toList());

        page.setRows(list);

        return page;
    }

    @Override
    public R getQuestionnaire() {


        QueryWrapper<Question> questionQueryWrapper = new QueryWrapper<>();
        questionQueryWrapper.eq("status",1);
        questionQueryWrapper.orderByAsc("question_num");
        //获取该问卷的问题
        List<Question> questions = questionMapper.selectList(questionQueryWrapper);

        //遍历问题
        List<QuestionDTO> list = questions.stream().map(question -> {

            QuestionDTO questionDTO = new QuestionDTO();

            BeanUtils.copyProperties(question, questionDTO);
            //获取题目对应的选项
            List<Options> options = optionsMapper.selectList(new QueryWrapper<Options>().eq("question_id", question.getId()).orderByAsc("options_num"));
            questionDTO.setOptions(options);

            return questionDTO;
        }).collect(Collectors.toList());

        return R.ok(list);
    }

    @Override
    public List<Question> getQuestionnaireList(String code) {
        return questionMapper.selectList(new QueryWrapper<Question>().eq("questionnaire_num",code));
    }



}
