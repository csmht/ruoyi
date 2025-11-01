package com.ruoyi.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.system.domain.Canteen;
import com.ruoyi.system.domain.dto.CanteenDTO;
import com.ruoyi.system.service.CanteenService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author CJJ
 * @create 2022-08-10 11:02
 */
@RestController
@RequestMapping("/canteen")
public class CanteenController {

    @Autowired
    private CanteenService canteenService;


    @GetMapping("/get/{canteenId}")
    public R getCanteenByCanteenNum(@PathVariable("canteenId") String canteenId){

        if(canteenId == null || "".equals(canteenId)){
            return R.fail(HttpStatus.BAD_REQUEST,"饭堂id为空");
        }
        Canteen canteen = canteenService.getById(canteenId);
        CanteenDTO canteenDTO = new CanteenDTO();
        BeanUtils.copyProperties(canteen,canteenDTO);
        return R.ok(canteenDTO);
    }

    @GetMapping("/getAll")
    public R getAllCanteen(){

        List<Canteen> list = canteenService.list();
        return R.ok(list);
    }
}
