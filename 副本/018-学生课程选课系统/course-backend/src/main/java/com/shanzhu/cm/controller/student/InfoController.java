package com.shanzhu.cm.controller.student;

import com.shanzhu.cm.config.themis.annotation.Student;
import com.shanzhu.cm.controller.BaseController;
import com.shanzhu.cm.service.student.InfoService;
import com.shanzhu.cm.model.vo.request.StudentInfoFormVO;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Student
@RequestMapping("/student/info")
@RestController
public class InfoController extends BaseController {
    private final InfoService service;

    public InfoController(InfoService service) {
        this.service = service;
    }

    @GetMapping
    public ResultVO get() {
        return service.get();
    }

    @PutMapping
    public ResultVO update(@RequestBody @Validated StudentInfoFormVO formVO) {
        return service.update(formVO);
    }
}
