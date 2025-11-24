package com.shanzhu.cm.service.student;

import com.shanzhu.cm.manager.student.TimetableManager;
import com.shanzhu.cm.service.BaseService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

@Service("student_timetableService")
public class TimetableService extends BaseService {
    private final TimetableManager manager;

    public TimetableService(TimetableManager manager) {
        this.manager = manager;
    }

    public ResultVO get() {
        Integer studentId = getUserId();
        return result(manager.listStudentTimetable(studentId));
    }
}
