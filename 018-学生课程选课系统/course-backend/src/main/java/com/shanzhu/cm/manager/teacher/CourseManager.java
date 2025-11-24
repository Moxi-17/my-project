package com.shanzhu.cm.manager.teacher;

import com.shanzhu.cm.manager.BaseManager;
import com.shanzhu.cm.dao.StudentCourseDAO;
import com.shanzhu.cm.dao.TeacherDAO;
import com.shanzhu.cm.model.vo.response.table.CourseStudentItemVO;
import com.shanzhu.cm.model.vo.response.table.TeacherCourseItemVO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("teacher_CourseManager")
public class CourseManager extends BaseManager {
    private final TeacherDAO teacherDAO;
    private final StudentCourseDAO studentCourseDAO;

    public CourseManager(TeacherDAO teacherDAO, StudentCourseDAO studentCourseDAO) {
        this.teacherDAO = teacherDAO;
        this.studentCourseDAO = studentCourseDAO;
    }

    public List<TeacherCourseItemVO> listTeacherCourse(Integer teacherId) {
        return teacherDAO.listTeacherCourse(teacherId);
    }

    public List<CourseStudentItemVO> listCourseStudents(Integer courseId) {
        // 通过选课表获取该课程的所有学生
        return studentCourseDAO.listCourseStudents(courseId);
    }
}
