package com.shanzhu.cm.service;

import com.shanzhu.cm.manager.AttendanceManager;
import com.shanzhu.cm.model.entity.AttendanceEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AttendanceService extends BaseService {
    private final AttendanceManager manager;

    public AttendanceService(AttendanceManager manager) {
        this.manager = manager;
    }

    public ResultVO get(Integer id) {
        AttendanceEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("考勤记录Id: " + id + "不存在!");
        }
        return result(entity);
    }

    public ResultVO create(AttendanceEntity entity) {
        // 检查是否已存在相同的考勤记录
        AttendanceEntity existing = manager.getByCourseStudentDateTime(
            entity.getCourseId(), entity.getStudentId(), entity.getDate(), entity.getTime());
        if (existing != null) {
            return failedResult("该考勤记录已存在!");
        }
        
        // 确保日期正确设置
        if (entity.getDate() == null) {
            return failedResult("考勤日期不能为空!");
        }
        entity.setCreateTime(new Date());
        manager.create(entity);
        return result("添加成功");
    }

    public ResultVO update(AttendanceEntity entity) {
        AttendanceEntity origin = manager.get(entity.getId());
        if (origin == null) {
            return failedResult("考勤记录Id: " + entity.getId() + "不存在!");
        }
        manager.update(entity);
        return result("更新成功");
    }

    public ResultVO delete(Integer id) {
        AttendanceEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("考勤记录Id: " + id + "不存在!");
        }
        manager.delete(id);
        return result("删除成功");
    }

    public ResultVO listByCourseId(Integer courseId) {
        return result(manager.listByCourseId(courseId));
    }

    public ResultVO listByStudentId(Integer studentId) {
        return result(manager.listByStudentId(studentId));
    }

    public ResultVO listByCourseAndDate(Integer courseId, Date date) {
        return result(manager.listByCourseAndDate(courseId, date));
    }

    public ResultVO getPageCount(Integer courseId, Integer studentId, Date date) {
        return result(manager.getPageCount(courseId, studentId, date));
    }

    public ResultVO getPage(Integer index, Integer courseId, Integer studentId, Date date) {
        return result(manager.getPage(index, courseId, studentId, date));
    }
}

