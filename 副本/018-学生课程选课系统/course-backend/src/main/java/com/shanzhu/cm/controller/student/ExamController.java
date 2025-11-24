package com.shanzhu.cm.controller.student;

import com.shanzhu.cm.config.themis.annotation.Student;
import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.model.vo.response.ResultVO;
import com.shanzhu.cm.service.student.ExamService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学科 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@Student
@RequestMapping("/student/exam")
@RestController
public class ExamController extends BaseController {
    private final ExamService service;

    public ExamController(ExamService service) {
        this.service = service;
    }

    @RequestMapping("/list")
    public ResultVO list() {
        return service.list();
    }
}
