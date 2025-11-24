package com.shanzhu.cm.controller.teacher;

import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.model.vo.response.ResultVO;
import com.shanzhu.cm.service.teacher.CourseService;
import com.shanzhu.cm.config.themis.annotation.Teacher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Teacher
@RequestMapping("/teacher/course")
@RestController("teacher_courseController")
public class CourseController extends BaseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @RequestMapping("/list")
    public ResultVO list() {
        return service.list();
    }

    @GetMapping("/{courseId}/students")
    public ResultVO getCourseStudents(@PathVariable Integer courseId) {
        return service.getCourseStudents(courseId);
    }
}
