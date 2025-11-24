package com.shanzhu.cm.controller;

import com.shanzhu.cm.service.AttendanceService;
import com.shanzhu.cm.model.entity.AttendanceEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

/**
 * 考勤 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@RequestMapping("/attendance")
@RestController
public class AttendanceController extends BaseController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResultVO get(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public ResultVO create(@RequestBody @Validated AttendanceEntity entity) {
        return service.create(entity);
    }

    @DeleteMapping("/{id}")
    public ResultVO delete(@PathVariable Integer id) {
        return service.delete(id);
    }

    @PutMapping
    public ResultVO update(@RequestBody @Validated AttendanceEntity entity) {
        return service.update(entity);
    }

    @GetMapping("/course/{courseId}")
    public ResultVO listByCourseId(@PathVariable Integer courseId) {
        return service.listByCourseId(courseId);
    }

    @GetMapping("/student/{studentId}")
    public ResultVO listByStudentId(@PathVariable Integer studentId) {
        return service.listByStudentId(studentId);
    }

    @GetMapping("/course/{courseId}/date")
    public ResultVO listByCourseAndDate(@PathVariable Integer courseId, 
                                         @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return service.listByCourseAndDate(courseId, date);
    }

    @RequestMapping("/page/count")
    public ResultVO getPageCount(Integer courseId, Integer studentId, 
                                  @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return service.getPageCount(courseId, studentId, date);
    }

    @RequestMapping("/page")
    public ResultVO getPage(Integer courseId, Integer studentId, 
                            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return service.getPage(1, courseId, studentId, date);
    }

    @RequestMapping("/page/{index}")
    public ResultVO getPage(@PathVariable Integer index, Integer courseId, Integer studentId,
                            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return service.getPage(index, courseId, studentId, date);
    }
}





