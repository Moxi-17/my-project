package com.shanzhu.cm.controller.teacher;

import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.model.vo.response.ResultVO;
import com.shanzhu.cm.service.teacher.TimetableService;
import com.shanzhu.cm.config.themis.annotation.Teacher;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 选课 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@Teacher
@RequestMapping("/teacher/timetable")
@RestController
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
