package com.shanzhu.cm.service.teacher;

import com.shanzhu.cm.manager.teacher.TimetableManager;
import com.shanzhu.cm.service.BaseService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

@Service
public class TimetableService extends BaseService {
    private final TimetableManager manager;

    public TimetableService(TimetableManager manager) {
        this.manager = manager;
    }

    public ResultVO get() {
        Integer teacherId = getUserId();
        return result(manager.listTeacherTimetable(teacherId));
    }
}
