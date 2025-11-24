package com.shanzhu.cm.manager;

import com.shanzhu.cm.dao.AttendanceDAO;
import com.shanzhu.cm.model.entity.AttendanceEntity;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class AttendanceManager extends BaseManager {
    private final AttendanceDAO attendanceDAO;

    public AttendanceManager(AttendanceDAO attendanceDAO) {
        this.attendanceDAO = attendanceDAO;
    }

    public AttendanceEntity get(Integer id) {
        return attendanceDAO.get(id);
    }

    public AttendanceEntity getByCourseStudentDateTime(Integer courseId, Integer studentId, Date date, Integer time) {
        return attendanceDAO.getByCourseStudentDateTime(courseId, studentId, date, time);
    }

    public int create(AttendanceEntity entity) {
        return attendanceDAO.insert(entity);
    }

    public int update(AttendanceEntity entity) {
        return attendanceDAO.update(entity);
    }

    public int delete(Integer id) {
        return attendanceDAO.delete(id);
    }

    public List<AttendanceEntity> listByCourseId(Integer courseId) {
        return attendanceDAO.listByCourseId(courseId);
    }

    public List<AttendanceEntity> listByStudentId(Integer studentId) {
        return attendanceDAO.listByStudentId(studentId);
    }

    public List<AttendanceEntity> listByCourseAndDate(Integer courseId, Date date) {
        return attendanceDAO.listByCourseAndDate(courseId, date);
    }

    public int getPageCount(Integer courseId, Integer studentId, Date date) {
        int count = attendanceDAO.count(courseId, studentId, date);
        return calcPageCount(count, AttendanceDAO.PAGE_SIZE);
    }

    public List<AttendanceEntity> getPage(Integer index, Integer courseId, Integer studentId, Date date) {
        return attendanceDAO.getPage(index, courseId, studentId, date);
    }
}





