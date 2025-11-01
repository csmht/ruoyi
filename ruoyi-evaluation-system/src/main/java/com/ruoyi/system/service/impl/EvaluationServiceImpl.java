package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.*;
import com.ruoyi.system.domain.dto.*;
import com.ruoyi.system.domain.vo.QuestionnaireRecordExportVO;
import com.ruoyi.system.domain.vo.QuestionnaireStatisticsVO;
import com.ruoyi.system.domain.vo.QuestionnaireVO;
import com.ruoyi.system.mapper.*;
import com.ruoyi.system.service.EvaluationService;
import com.ruoyi.system.utils.EasyExcelUtils;
import com.ruoyi.system.common.NoModelWriteData;
import com.ruoyi.system.utils.PageUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @author CJJ
 * @create 2022-08-09 0:53
 */
@Service
public class EvaluationServiceImpl extends ServiceImpl<EvaluationMapper, Evaluation> implements EvaluationService {



    @Autowired
    private EvaluationMapper evaluationMapper;
    @Autowired
    private QuestionRecordMapper questionRecordMapper;
    @Autowired
    private QuestionMapper questionMapper;
    @Autowired
    private OptionsMapper optionsMapper;
    @Autowired
    private CanteenMapper canteenMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public R createQuestionnaireRecord(QuestionnaireVO questionnaireRecord) {

        Evaluation evaluation = new Evaluation();
        String id = UUID.randomUUID().toString().replace("-", "");
        //设置评价id
        evaluation.setId(id);
        //设置电话号码
        evaluation.setPhone(questionnaireRecord.getPhone());
        //设置问卷编号
        evaluation.setQuestionnaireNum(questionnaireRecord.getQuestionnaireNum());
        //设置总体评价
        evaluation.setScore(questionnaireRecord.getScore());
        //意见建议
        evaluation.setAdvice(questionnaireRecord.getAdvice());
        //评价饭堂
        evaluation.setCanteenId(questionnaireRecord.getCanteenId());
        System.out.println("------------------饭堂id"+questionnaireRecord.getCanteenId());

        //保存评价表
        evaluationMapper.insert(evaluation);

        if(questionnaireRecord.getQuestionRecord() != null && questionnaireRecord.getQuestionRecord().size() != 0){
            List<QuestionRecord> list = questionnaireRecord.getQuestionRecord().stream().map(questionRecordVO -> {
                QuestionRecord record = new QuestionRecord();
                //设置问题id
                record.setQuestionId(questionRecordVO.getQuestionId());
                //设置选项
                record.setOptions(questionRecordVO.getOptions());
                //设置评价表id
                record.setEvaluationId(id);
                //设置问卷编号
                record.setQuestionnaireNum(questionnaireRecord.getQuestionnaireNum());
                return record;
            }).collect(Collectors.toList());

            if(list.size() != 0){
                //保存问题记录
                questionRecordMapper.insertBatchSomeColumn(list);

            }
        }
        return R.ok();
    }

    @Override
    public MyPage<EvaluationDTO> getQuestionnaireRecordList(String code, String canteenId) {

        PageUtils<EvaluationDTO> pageUtils = new PageUtils<>();
        MyPage<EvaluationDTO> page = pageUtils.startPage();
        QueryWrapper<Evaluation> evaluationQueryWrapper = new QueryWrapper<Evaluation>()
                .eq("questionnaire_num", code)
                .eq("canteen_id", canteenId)
                .orderByDesc("create_time");

        //获取评价
        Page<Evaluation> newPage = new Page<>(page.getPageNum(), page.getPageSize());

        Page<Evaluation> p = evaluationMapper.selectPage(newPage, evaluationQueryWrapper);
        //记录
        List<Evaluation> evaluations  = p.getRecords();
        //设置行数
        page.setTotal(p.getTotal());

        List<EvaluationDTO> evaluationDTOList = new ArrayList<>();
        //遍历所有评价获取评价对应的选项
        evaluations.forEach(evaluation -> {

            EvaluationDTO evaluationDTO = new EvaluationDTO();
            BeanUtils.copyProperties(evaluation,evaluationDTO);

            List<QuestionRecordDTO> list = questionRecordMapper.getQuestionRecordByEid(evaluation.getId(),code);
            evaluationDTO.setQuestionRecord(list);
            evaluationDTOList.add(evaluationDTO);


        });
        page.setRows(evaluationDTOList);
        return page;
    }

    @Override
    public R getQuestionnaireStatistics(QuestionnaireStatisticsVO questionnaireStatistics) {

        AtomicReference<Double> source = new AtomicReference<>(0.0);

        QueryWrapper<Evaluation> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("questionnaire_num",questionnaireStatistics.getQuestionnaireNum())
                .eq("canteen_id",questionnaireStatistics.getCanteenId());
        if(questionnaireStatistics.getStartTime() != null){
            queryWrapper.ge("create_time",questionnaireStatistics.getStartTime());
        }
        if(questionnaireStatistics.getEndTime() != null){
            queryWrapper.le("create_time",questionnaireStatistics.getEndTime());
        }

        //获取所有评价记录
        List<Evaluation> evaluations = evaluationMapper.selectList(queryWrapper);
        //如果问卷记录为空
        if(evaluations.size() == 0){
            return R.fail("问卷记录为空");
        }
        //返回统计结果DTO类
        QuestionnaireStatisticsDTO questionnaireStatisticsDTO = new QuestionnaireStatisticsDTO();
        //设置问卷编号
        questionnaireStatisticsDTO.setQuestionnaireNum(questionnaireStatistics.getQuestionnaireNum());
        //饭堂id
        questionnaireStatisticsDTO.setCanteenId(questionnaireStatistics.getCanteenId());
        //评价总人数
        questionnaireStatisticsDTO.setHeadcount(evaluations.size());
        //问题统计
        List<QuestionCountDTO> questionCountDTO = new ArrayList<>();

        Map<String,Map<Integer,Integer>> questionCountMap = new HashMap<>();
        //获取题目
        List<Question> questions = questionMapper.selectList(new QueryWrapper<Question>().eq("questionnaire_num", questionnaireStatistics.getQuestionnaireNum()));
        Map<String,String> questionDescriptionMap = new HashMap<>();
        Map<String,Map<Integer,String>> optionsDescriptionMap = new HashMap<>();
        questions.forEach(question -> {
            Map<Integer,Integer> optionsMap = new HashMap<>();
            List<Options> options = optionsMapper.selectList(new QueryWrapper<Options>().eq("question_id", question.getId()));
            Map<Integer, String> map = new HashMap<>();
            options.forEach(o -> {
                optionsMap.put(o.getOptionsNum(),0);
                map.put(o.getOptionsNum(),o.getOptionsDescription());
            });
            questionCountMap.put(question.getId(),optionsMap);
            questionDescriptionMap.put(question.getId(),question.getQuestionDescription());


            optionsDescriptionMap.put(question.getId(),map);
        });

        //遍历记录
        evaluations.forEach(evaluation -> {
            //总分
            source.updateAndGet(v -> v + evaluation.getScore());
            //获取记录
            List<QuestionRecord> questionRecords = questionRecordMapper.selectList(new QueryWrapper<QuestionRecord>().eq("evaluation_id", evaluation.getId()));
            //统计选择
            questionRecords.forEach(questionRecord -> {
                questionCountMap.get(questionRecord.getQuestionId()).replace(questionRecord.getOptions(), questionCountMap.get(questionRecord.getQuestionId()).get(questionRecord.getOptions()) + 1);
            });
        });

        for (Map.Entry<String, Map<Integer, Integer>> entry : questionCountMap.entrySet()) {
            //获取问题id
            String questionId = entry.getKey();

            QuestionCountDTO questionCount = new QuestionCountDTO();
            questionCount.setQuestionId(questionId);
            questionCount.setQuestionDescription(questionDescriptionMap.get(questionId));
            //获取选项统计
            Map<Integer, Integer> options = entry.getValue();

            List<OptionsCountDTO> optionsCounts = new ArrayList<>();

            for (Map.Entry<Integer, Integer> option : options.entrySet()){
                //选项序号
                Integer key = option.getKey();
                //选项描述
                String description = optionsDescriptionMap.get(questionId).get(key);
                //选择人数
                Integer value = option.getValue();
                OptionsCountDTO optionsCountDTO = new OptionsCountDTO();
                optionsCountDTO.setOptions(key);
                optionsCountDTO.setHeadcount(value);
                optionsCountDTO.setDescription(description);
                optionsCounts.add(optionsCountDTO);

            }
            //选项统计
            questionCount.setOptionsCounts(optionsCounts);

            questionCountDTO.add(questionCount);
        }
        //平均分
        questionnaireStatisticsDTO.setAverSource(source.get() / evaluations.size());
        //问题统计
        questionnaireStatisticsDTO.setQuestionCounts(questionCountDTO);
        return R.ok(questionnaireStatisticsDTO);
    }

    @Override
    public void exportQuestionnaireRecords(QuestionnaireRecordExportVO exportVO, HttpServletResponse response) {

        NoModelWriteData data = new NoModelWriteData();
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<String> head = new ArrayList<>();
        List<String> dataStrMap = new ArrayList<>();

        //设置表头
        head.add("流水号");
        dataStrMap.add("id");
        head.add("饭堂名称");
        dataStrMap.add("canteenName");
        head.add("评价时间");
        dataStrMap.add("createTime");
        //获取问题
        List<Question> questions = questionMapper.selectList(new QueryWrapper<Question>().eq("questionnaire_num", exportVO.getCode()).orderByAsc("question_num"));
        questions.forEach(question -> {
            head.add(question.getQuestionDescription());
            dataStrMap.add(question.getId());
        });
        head.add("总体评价");
        dataStrMap.add("score");
        head.add("意见建议");
        dataStrMap.add("advice");
        head.add("联系方式");
        dataStrMap.add("phone");


        List<QuestionnaireRecordExportDTO> records = evaluationMapper.getQuestionnaireRecords(exportVO.getCode(),exportVO.getCanteenId());

        //获取当前查询的饭堂名称
        Canteen canteen = canteenMapper.selectById(exportVO.getCanteenId());
        String canteenName = null;
        //查询结果不为空
        if(canteen != null){
         canteenName = canteen.getCanteenName();
        }

        for (int j = 0; j < records.size(); j += questions.size()) {

            Map<String,Object> map = new HashMap<>();
            for (int i = 0; i < questions.size() && j + i < records.size(); i++) {

                map.putIfAbsent("id",records.get(j+i).getId());
                map.putIfAbsent("score",records.get(j+i).getScore());
                map.putIfAbsent("phone",records.get(j+i).getPhone());
                map.putIfAbsent("advice",records.get(j+i).getAdvice());
                map.putIfAbsent("canteenName",canteenName);
                map.putIfAbsent("createTime",records.get(j+i).getCreateTime());
                map.put(records.get(j+i).getQuestionId(),records.get(j+i).getOptionsDescription());

            }
            dataList.add(map);

        }

        data.setDataList(dataList);
        data.setHeadMap(head);
        data.setDataStrMap(dataStrMap);

        try {
            new EasyExcelUtils().write(data,response);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
