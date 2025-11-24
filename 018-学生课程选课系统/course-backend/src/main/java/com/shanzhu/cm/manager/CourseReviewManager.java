package com.shanzhu.cm.manager;

import com.shanzhu.cm.dao.CourseReviewDAO;
import com.shanzhu.cm.model.entity.CourseReviewEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CourseReviewManager extends BaseManager {
    private final CourseReviewDAO courseReviewDAO;

    public CourseReviewManager(CourseReviewDAO courseReviewDAO) {
        this.courseReviewDAO = courseReviewDAO;
    }

    public CourseReviewEntity get(Integer id) {
        return courseReviewDAO.get(id);
    }

    public CourseReviewEntity getByCourseAndStudent(Integer courseId, Integer studentId) {
        return courseReviewDAO.getByCourseAndStudent(courseId, studentId);
    }

    public CourseReviewEntity getByCourseAndStudentAnyStatus(Integer courseId, Integer studentId) {
        return courseReviewDAO.getByCourseAndStudentAnyStatus(courseId, studentId);
    }

    public int create(CourseReviewEntity entity) {
        return courseReviewDAO.insert(entity);
    }

    public int update(CourseReviewEntity entity) {
        return courseReviewDAO.update(entity);
    }

    public int delete(Integer id) {
        return courseReviewDAO.delete(id);
    }

    public List<CourseReviewEntity> listByCourseId(Integer courseId) {
        return courseReviewDAO.listByCourseId(courseId);
    }

    public List<CourseReviewEntity> listByStudentId(Integer studentId) {
        return courseReviewDAO.listByStudentId(studentId);
    }

    public int getPageCount(Integer courseId, Integer studentId) {
        int count = courseReviewDAO.count(courseId, studentId);
        return calcPageCount(count, CourseReviewDAO.PAGE_SIZE);
    }

    public List<CourseReviewEntity> getPage(Integer index, Integer courseId, Integer studentId) {
        return courseReviewDAO.getPage(index, courseId, studentId);
    }
}


