package com.ruoyi.system.controller;

import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.dto.QuestionnaireDTO;
import com.ruoyi.system.domain.vo.QuestionRecordVO;
import com.ruoyi.system.domain.vo.QuestionVO;
import com.ruoyi.system.domain.vo.QuestionnaireStatisticsVO;
import com.ruoyi.system.domain.vo.QuestionnaireVO;
import com.ruoyi.system.service.EvaluationService;
import com.ruoyi.system.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-08 15:22
 */
@RestController
@RequestMapping("/questionnaire")
public class QuestionnaireController extends BaseController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private EvaluationService evaluationService;


    @PostMapping("/{code}")
    public R getQuestionnaire(@PathVariable("code") String code){
        if(code == null || "".equals(code)){
            return R.fail(HttpStatus.BAD_REQUEST,"问卷编号为空");
        }

        return questionService.getQuestionnaireByCode(code);
    }

    @GetMapping("/getActive")
    public R getActiveQuestionnaire(){
        return questionService.getQuestionnaire();
    }

    @PostMapping("/create")
    public R createQuestionnaireRecord(@RequestBody QuestionnaireVO questionnaireRecord){

        if(questionnaireRecord.getCanteenId() == null){
            return R.fail(400,"请扫码后再填写问卷");
        }
        if(questionnaireRecord.getScore() == null){
            return R.fail(400,"评分不能为空");
        }

        if(questionnaireRecord.getScore() > 100 || questionnaireRecord.getScore() < 0){
            return R.fail(400,"评分区间 0-100");
        }
        return evaluationService.createQuestionnaireRecord(questionnaireRecord);

    }

    @PostMapping("/getQuestionnaireStatistics")
    public R questionnaireStatistics(@RequestBody QuestionnaireStatisticsVO questionnaireStatistics){

        return evaluationService.getQuestionnaireStatistics(questionnaireStatistics);

    }


    @GetMapping("/getAll")
    public R getAllQuestionnaire(){

        return R.ok(questionService.getAllQuestionnaire());

    }



}
