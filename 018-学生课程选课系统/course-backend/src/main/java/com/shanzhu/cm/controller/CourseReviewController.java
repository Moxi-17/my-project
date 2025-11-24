package com.shanzhu.cm.controller;

import com.shanzhu.cm.service.CourseReviewService;
import com.shanzhu.cm.model.entity.CourseReviewEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 课程评价 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@RequestMapping("/course-review")
@RestController
public class CourseReviewController extends BaseController {
    private final CourseReviewService service;

    public CourseReviewController(CourseReviewService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResultVO get(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public ResultVO create(@RequestBody @Validated CourseReviewEntity entity) {
        return service.create(entity);
    }

    @DeleteMapping("/{id}")
    public ResultVO delete(@PathVariable Integer id) {
        return service.delete(id);
    }

    @PutMapping
    public ResultVO update(@RequestBody @Validated CourseReviewEntity entity) {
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

    @RequestMapping("/page/count")
    public ResultVO getPageCount(Integer courseId, Integer studentId) {
        return service.getPageCount(courseId, studentId);
    }

    @RequestMapping("/page")
    public ResultVO getPage(Integer courseId, Integer studentId) {
        return service.getPage(1, courseId, studentId);
    }

    @RequestMapping("/page/{index}")
    public ResultVO getPage(@PathVariable Integer index, Integer courseId, Integer studentId) {
        return service.getPage(index, courseId, studentId);
    }
}





