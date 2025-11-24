package com.shanzhu.cm.service.teacher;

import com.shanzhu.cm.manager.teacher.CourseManager;
import com.shanzhu.cm.service.BaseService;
import com.shanzhu.cm.model.vo.response.ResultVO;
import com.shanzhu.cm.model.vo.response.table.TeacherCourseItemVO;
import com.shanzhu.cm.util.LessonTimeConverter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("teacher_courseService")
public class CourseService extends BaseService {
    private final CourseManager manager;
    private final LessonTimeConverter lessonTimeConverter;

    public CourseService(CourseManager manager, LessonTimeConverter lessonTimeConverter) {
        this.manager = manager;
        this.lessonTimeConverter = lessonTimeConverter;
    }

    public ResultVO list() {
        Integer teacherId = getUserId();

        List<TeacherCourseItemVO> list = manager.listTeacherCourse(teacherId);
        for (TeacherCourseItemVO vo : list) {
            vo.setTime(lessonTimeConverter.covertTimePart(vo.getTime()));
        }

        return result(list);
    }

    public ResultVO getCourseStudents(Integer courseId) {
        Integer teacherId = getUserId();
        // 验证课程是否属于该教师
        List<TeacherCourseItemVO> courses = manager.listTeacherCourse(teacherId);
        boolean hasCourse = courses.stream().anyMatch(c -> c.getId().equals(courseId));
        if (!hasCourse) {
            return failedResult("您没有权限访问此课程");
        }
        return result(manager.listCourseStudents(courseId));
    }
}
