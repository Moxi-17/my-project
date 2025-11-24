package com.shanzhu.cm.service;

import com.shanzhu.cm.manager.HomeworkManager;
import com.shanzhu.cm.model.entity.HomeworkEntity;
import com.shanzhu.cm.model.entity.HomeworkSubmitEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class HomeworkService extends BaseService {
    private final HomeworkManager manager;

    public HomeworkService(HomeworkManager manager) {
        this.manager = manager;
    }

    // Homework methods
    public ResultVO get(Integer id) {
        HomeworkEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("作业Id: " + id + "不存在!");
        }
        return result(entity);
    }

    public ResultVO create(HomeworkEntity entity) {
        entity.setTeacherId(getUserId());
        manager.create(entity);
        return result("添加成功");
    }

    public ResultVO update(HomeworkEntity entity) {
        HomeworkEntity origin = manager.get(entity.getId());
        if (origin == null) {
            return failedResult("作业Id: " + entity.getId() + "不存在!");
        }
        if (!origin.getTeacherId().equals(getUserId())) {
            return failedResult("无权修改此作业!");
        }
        manager.update(entity);
        return result("更新成功");
    }

    public ResultVO delete(Integer id) {
        HomeworkEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("作业Id: " + id + "不存在!");
        }
        if (!entity.getTeacherId().equals(getUserId())) {
            return failedResult("无权删除此作业!");
        }
        manager.delete(id);
        return result("删除成功");
    }

    public ResultVO listByCourseId(Integer courseId) {
        return result(manager.listByCourseId(courseId));
    }

    public ResultVO listByTeacherId(Integer teacherId) {
        return result(manager.listByTeacherId(teacherId));
    }

    public ResultVO getPageCount(Integer courseId, Integer teacherId) {
        return result(manager.getPageCount(courseId, teacherId));
    }

    public ResultVO getPage(Integer index, Integer courseId, Integer teacherId) {
        return result(manager.getPage(index, courseId, teacherId));
    }

    // HomeworkSubmit methods
    public ResultVO getSubmit(Integer id) {
        HomeworkSubmitEntity entity = manager.getSubmit(id);
        if (entity == null) {
            return failedResult("提交记录Id: " + id + "不存在!");
        }
        return result(entity);
    }

    public ResultVO createSubmit(HomeworkSubmitEntity entity) {
        entity.setStudentId(getUserId());
        entity.setSubmitTime(new Date());
        entity.setStatus(1); // 已提交
        
        // 检查是否已经提交过
        HomeworkSubmitEntity existing = manager.getSubmitByHomeworkAndStudent(
            entity.getHomeworkId(), entity.getStudentId());
        if (existing != null) {
            return failedResult("该作业已经提交过了!");
        }
        
        manager.createSubmit(entity);
        return result("提交成功");
    }

    public ResultVO updateSubmit(HomeworkSubmitEntity entity) {
        HomeworkSubmitEntity origin = manager.getSubmit(entity.getId());
        if (origin == null) {
            return failedResult("提交记录Id: " + entity.getId() + "不存在!");
        }
        if (!origin.getStudentId().equals(getUserId())) {
            return failedResult("无权修改此提交!");
        }
        manager.updateSubmit(entity);
        return result("更新成功");
    }

    public ResultVO gradeSubmit(HomeworkSubmitEntity entity) {
        HomeworkSubmitEntity origin = manager.getSubmit(entity.getId());
        if (origin == null) {
            return failedResult("提交记录Id: " + entity.getId() + "不存在!");
        }
        
        // 检查是否有权限批改（需要是作业的教师）
        HomeworkEntity homework = manager.get(origin.getHomeworkId());
        if (homework == null || !homework.getTeacherId().equals(getUserId())) {
            return failedResult("无权批改此作业!");
        }
        
        entity.setStatus(2); // 已批改
        manager.updateSubmit(entity);
        return result("批改成功");
    }

    public ResultVO listSubmitByHomeworkId(Integer homeworkId) {
        return result(manager.listSubmitByHomeworkId(homeworkId));
    }

    public ResultVO listSubmitByStudentId(Integer studentId) {
        return result(manager.listSubmitByStudentId(studentId));
    }

    public ResultVO getSubmitPageCount(Integer homeworkId, Integer studentId) {
        return result(manager.getSubmitPageCount(homeworkId, studentId));
    }

    public ResultVO getSubmitPage(Integer index, Integer homeworkId, Integer studentId) {
        return result(manager.getSubmitPage(index, homeworkId, studentId));
    }
}

