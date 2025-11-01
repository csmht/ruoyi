package com.ruoyi.web.controller.evaluation;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageDomain;
import com.ruoyi.common.core.page.TableDataInfo;

import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.domain.Canteen;

import com.ruoyi.system.domain.vo.CanteenNameVO;
import com.ruoyi.system.service.CanteenService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-09 15:52
 */
//@Anonymous
@RestController
@RequestMapping("/admin/canteen")
public class CanteenAdminController extends BaseController {

    @Autowired
    private CanteenService canteenService;



    @PostMapping("/add/{canteenName}")
    public R add(@PathVariable("canteenName") String canteenName){

        if (canteenName == null || "".equals(canteenName)){
            return R.fail("饭堂名不能为空");
        }

        //根据饭堂名查询
        Canteen c = canteenService.getOne(new QueryWrapper<Canteen>().eq("canteen_name", canteenName));
        //如果已经存在饭堂返回已存在
        if(c != null){
            return  R.fail(HttpStatus.BAD_REQUEST,"饭堂已存在");
        }
        String canteenId = UUID.randomUUID().toString().replace("-", "");
        //新建饭堂
        Canteen canteen = new Canteen();
        canteen.setCanteenName(canteenName);
        canteen.setId(canteenId);
        //保存饭堂记录
        boolean isSuccess = canteenService.save(canteen);

        if (isSuccess){
            return R.ok(canteenId);
        }

        return R.fail("新增饭堂出错");
    }

    @PostMapping("/delete/{id}")
    public R delete(@PathVariable("id") String id){

        boolean isSuccess = canteenService.removeById(id);

        return isSuccess ? R.ok() : R.fail();

    }

    @GetMapping("/list")
    public R list(@Param("key") String key){

        List<Canteen> canteens;
        if(key == null || "".equals(key)){
            canteens = canteenService.list();
        }else {
            canteens = canteenService.list(new QueryWrapper<Canteen>().like("canteen_name", key));
        }

        return R.ok(canteens);

    }

    @PostMapping("/updateName")
    public R updateCanteenName(@RequestBody @NotNull CanteenNameVO canteenNameVO){

        String newCanteenName = canteenNameVO.getNewCanteenName();
        if (newCanteenName == null || "".equals(newCanteenName)){
            return R.fail("饭堂名不能为空");
        }

        //根据饭堂名查询
        Canteen c = canteenService.getOne(new QueryWrapper<Canteen>().eq("canteen_name", newCanteenName));
        //如果已经存在饭堂返回已存在
        if(c != null){
            return  R.fail(HttpStatus.BAD_REQUEST,"饭堂名已存在");
        }

        //修改饭堂名
        canteenService.update(new UpdateWrapper<Canteen>()
                .set("canteen_name",newCanteenName)
                .eq("id",canteenNameVO.getId()));

        return R.ok();
    }

}
