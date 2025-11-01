package com.ruoyi.web.controller.evaluation;




import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.constant.HttpStatus;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.common.MyPage;
import com.ruoyi.system.domain.Question;
import com.ruoyi.system.domain.dto.EvaluationDTO;
import com.ruoyi.system.domain.dto.QuestionnaireDTO;
import com.ruoyi.system.domain.vo.QuestionVO;
import com.ruoyi.system.domain.vo.QuestionnaireGetVO;
import com.ruoyi.system.domain.vo.QuestionnaireRecordExportVO;
import com.ruoyi.system.service.EvaluationService;
import com.ruoyi.system.service.OptionsService;
import com.ruoyi.system.service.QuestionService;
import com.ruoyi.system.utils.PageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;



/**
 * @author CJJ
 * @create 2022-08-09 16:52
 */
@Anonymous
@RestController
@RequestMapping("/admin/questionnaire")
public class QuestionnaireAdminController extends BaseController {

    @Autowired
    private QuestionService questionService;

    @Autowired
    private EvaluationService evaluationService;

    @Autowired
    private OptionsService optionsService;

    @PostMapping("/add")
    public R add(@RequestBody List<QuestionVO> questionnaire){
        return questionService.createQuestionnaire(questionnaire);
    }

    @GetMapping("/{code}")
    public R getQuestionnaire(@PathVariable("code") String code){
        if(code == null || "".equals(code)){
            return R.fail(HttpStatus.BAD_REQUEST,"问卷编号为空");
        }

        return questionService.getQuestionnaireByCode(code);
    }

    @PostMapping("/delete/{code}")
    @Transactional(rollbackFor = Exception.class)
    public R delete(@PathVariable("code") String code){



        List<Question> list =  questionService.getQuestionnaireList(code);
        if(list.get(0).getStatus().equals(1)){
            return R.fail(400,"问卷正在使用,无法删除");
        }
        List<String> ids = list.stream().map(Question::getId).collect(Collectors.toList());
        //删除问题
        boolean isSuccess = questionService.removeByIds(ids);
        //删除选项
        boolean remove = optionsService.removeByQuestionsIds(ids);

        return remove && isSuccess ? R.ok() : R.fail();

    }

    @GetMapping("/setActive/{code}")
    public R setQuestionnaireStatusActive(@PathVariable("code") String code){

        return questionService.setQuestionnaireStatusActiveByCode(code);
    }


    @GetMapping("/list/questionnaires")
    public TableDataInfo getAllQuestionnaire(){

        MyPage<QuestionnaireDTO> list = questionService.getAllQuestionnaire();
        return PageUtils.getDataTable(list);
    }

    @PostMapping("/list/questionnaireRecord")
    public TableDataInfo getAllQuestionnaireRecord(QuestionnaireGetVO questionnaireGet){

        MyPage<EvaluationDTO> list = evaluationService.getQuestionnaireRecordList(questionnaireGet.getQuestionnaireNum(), questionnaireGet.getCanteenId());

        return PageUtils.getDataTable(list);

    }


    @PostMapping("/export")
    public void exportQuestionnaireRecords(@RequestBody QuestionnaireRecordExportVO exportVO, HttpServletResponse response){

        evaluationService.exportQuestionnaireRecords(exportVO,response);
    }

}
