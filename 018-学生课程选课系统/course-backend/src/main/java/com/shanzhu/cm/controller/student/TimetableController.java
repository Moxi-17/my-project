package com.shanzhu.cm.controller.student;

import com.shanzhu.cm.config.themis.annotation.Student;
import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.service.student.TimetableService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 选课 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@Student
@RequestMapping("/student/timetable")
@RestController("student_timeTableController")
public class TimetableController extends BaseController {
    private final TimetableService service;

    public TimetableController(TimetableService service) {
        this.service = service;
    }

    @RequestMapping
    public ResultVO get() {
        return service.get();
    }
}
