package com.shanzhu.cm.service.student;

import com.shanzhu.cm.manager.student.ExamManager;
import com.shanzhu.cm.service.BaseService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

@Service
public class ExamService extends BaseService {
    private final ExamManager manager;

    public ExamService(ExamManager manager) {
        this.manager = manager;
    }

    public ResultVO list() {
        return result(manager.listStudentExam(getUserId()));
    }
}
