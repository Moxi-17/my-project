package com.shanzhu.cm.controller;

import com.shanzhu.cm.service.HomeworkService;
import com.shanzhu.cm.model.entity.HomeworkEntity;
import com.shanzhu.cm.model.entity.HomeworkSubmitEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 作业 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@RequestMapping("/homework")
@RestController
public class HomeworkController extends BaseController {
    private final HomeworkService service;

    public HomeworkController(HomeworkService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResultVO get(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public ResultVO create(@RequestBody @Validated HomeworkEntity entity) {
        return service.create(entity);
    }

    @DeleteMapping("/{id}")
    public ResultVO delete(@PathVariable Integer id) {
        return service.delete(id);
    }

    @PutMapping
    public ResultVO update(@RequestBody @Validated HomeworkEntity entity) {
        return service.update(entity);
    }

    @GetMapping("/course/{courseId}")
    public ResultVO listByCourseId(@PathVariable Integer courseId) {
        return service.listByCourseId(courseId);
    }

    @GetMapping("/teacher/{teacherId}")
    public ResultVO listByTeacherId(@PathVariable Integer teacherId) {
        return service.listByTeacherId(teacherId);
    }

    @RequestMapping("/page/count")
    public ResultVO getPageCount(Integer courseId, Integer teacherId) {
        return service.getPageCount(courseId, teacherId);
    }

    @RequestMapping("/page")
    public ResultVO getPage(Integer courseId, Integer teacherId) {
        return service.getPage(1, courseId, teacherId);
    }

    @RequestMapping("/page/{index}")
    public ResultVO getPage(@PathVariable Integer index, Integer courseId, Integer teacherId) {
        return service.getPage(index, courseId, teacherId);
    }

    // HomeworkSubmit endpoints
    @GetMapping("/submit/{id}")
    public ResultVO getSubmit(@PathVariable Integer id) {
        return service.getSubmit(id);
    }

    @PostMapping("/submit")
    public ResultVO createSubmit(@RequestBody @Validated HomeworkSubmitEntity entity) {
        return service.createSubmit(entity);
    }

    @PutMapping("/submit")
    public ResultVO updateSubmit(@RequestBody @Validated HomeworkSubmitEntity entity) {
        return service.updateSubmit(entity);
    }

    @PutMapping("/submit/grade")
    public ResultVO gradeSubmit(@RequestBody @Validated HomeworkSubmitEntity entity) {
        return service.gradeSubmit(entity);
    }

    @GetMapping("/submit/homework/{homeworkId}")
    public ResultVO listSubmitByHomeworkId(@PathVariable Integer homeworkId) {
        return service.listSubmitByHomeworkId(homeworkId);
    }

    @GetMapping("/submit/student/{studentId}")
    public ResultVO listSubmitByStudentId(@PathVariable Integer studentId) {
        return service.listSubmitByStudentId(studentId);
    }

    @RequestMapping("/submit/page/count")
    public ResultVO getSubmitPageCount(Integer homeworkId, Integer studentId) {
        return service.getSubmitPageCount(homeworkId, studentId);
    }

    @RequestMapping("/submit/page")
    public ResultVO getSubmitPage(Integer homeworkId, Integer studentId) {
        return service.getSubmitPage(1, homeworkId, studentId);
    }

    @RequestMapping("/submit/page/{index}")
    public ResultVO getSubmitPage(@PathVariable Integer index, Integer homeworkId, Integer studentId) {
        return service.getSubmitPage(index, homeworkId, studentId);
    }
}





