package com.shanzhu.cm.controller.student;

import com.shanzhu.cm.config.themis.annotation.Student;
import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.service.student.CourseService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@Student
@RequestMapping("/student/course")
@RestController("student_courseController")
public class CourseController extends BaseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @RequestMapping("/list")
    public ResultVO list() {
        return service.list();
    }

    @DeleteMapping("/{id}")
    public ResultVO delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
