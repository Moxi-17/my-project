package com.shanzhu.cm.manager;

import com.shanzhu.cm.dao.HomeworkDAO;
import com.shanzhu.cm.dao.HomeworkSubmitDAO;
import com.shanzhu.cm.model.entity.HomeworkEntity;
import com.shanzhu.cm.model.entity.HomeworkSubmitEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HomeworkManager extends BaseManager {
    private final HomeworkDAO homeworkDAO;
    private final HomeworkSubmitDAO homeworkSubmitDAO;

    public HomeworkManager(HomeworkDAO homeworkDAO, HomeworkSubmitDAO homeworkSubmitDAO) {
        this.homeworkDAO = homeworkDAO;
        this.homeworkSubmitDAO = homeworkSubmitDAO;
    }

    public HomeworkEntity get(Integer id) {
        return homeworkDAO.get(id);
    }

    public int create(HomeworkEntity entity) {
        return homeworkDAO.insert(entity);
    }

    public int update(HomeworkEntity entity) {
        return homeworkDAO.update(entity);
    }

    public int delete(Integer id) {
        return homeworkDAO.delete(id);
    }

    public List<HomeworkEntity> listByCourseId(Integer courseId) {
        return homeworkDAO.listByCourseId(courseId);
    }

    public List<HomeworkEntity> listByTeacherId(Integer teacherId) {
        return homeworkDAO.listByTeacherId(teacherId);
    }

    public int getPageCount(Integer courseId, Integer teacherId) {
        int count = homeworkDAO.count(courseId, teacherId);
        return calcPageCount(count, HomeworkDAO.PAGE_SIZE);
    }

    public List<HomeworkEntity> getPage(Integer index, Integer courseId, Integer teacherId) {
        return homeworkDAO.getPage(index, courseId, teacherId);
    }

    // HomeworkSubmit methods
    public HomeworkSubmitEntity getSubmit(Integer id) {
        return homeworkSubmitDAO.get(id);
    }

    public HomeworkSubmitEntity getSubmitByHomeworkAndStudent(Integer homeworkId, Integer studentId) {
        return homeworkSubmitDAO.getByHomeworkAndStudent(homeworkId, studentId);
    }

    public int createSubmit(HomeworkSubmitEntity entity) {
        return homeworkSubmitDAO.insert(entity);
    }

    public int updateSubmit(HomeworkSubmitEntity entity) {
        return homeworkSubmitDAO.update(entity);
    }

    public int deleteSubmit(Integer id) {
        return homeworkSubmitDAO.delete(id);
    }

    public List<HomeworkSubmitEntity> listSubmitByHomeworkId(Integer homeworkId) {
        return homeworkSubmitDAO.listByHomeworkId(homeworkId);
    }

    public List<HomeworkSubmitEntity> listSubmitByStudentId(Integer studentId) {
        return homeworkSubmitDAO.listByStudentId(studentId);
    }

    public int getSubmitPageCount(Integer homeworkId, Integer studentId) {
        int count = homeworkSubmitDAO.count(homeworkId, studentId);
        return calcPageCount(count, HomeworkSubmitDAO.PAGE_SIZE);
    }

    public List<HomeworkSubmitEntity> getSubmitPage(Integer index, Integer homeworkId, Integer studentId) {
        return homeworkSubmitDAO.getPage(index, homeworkId, studentId);
    }
}





