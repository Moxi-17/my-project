package com.shanzhu.cm.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.cm.dao.mapper.CourseReviewMapper;
import com.shanzhu.cm.model.entity.CourseReviewEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseReviewDAO extends BaseDAO {
    public static final int PAGE_SIZE = 20;
    private final CourseReviewMapper mapper;

    public CourseReviewDAO(CourseReviewMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(CourseReviewEntity entity) {
        return mapper.insert(entity);
    }

    public int delete(Integer id) {
        return mapper.deleteById(id);
    }

    public CourseReviewEntity get(Integer id) {
        return mapper.selectById(id);
    }

    public int update(CourseReviewEntity entity) {
        return mapper.updateById(entity);
    }

    public CourseReviewEntity getByCourseAndStudent(Integer courseId, Integer studentId) {
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourseReviewEntity::getCourseId, courseId);
        wrapper.eq(CourseReviewEntity::getStudentId, studentId);
        wrapper.eq(CourseReviewEntity::getStatus, 1);
        return mapper.selectOne(wrapper);
    }

    public CourseReviewEntity getByCourseAndStudentAnyStatus(Integer courseId, Integer studentId) {
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourseReviewEntity::getCourseId, courseId);
        wrapper.eq(CourseReviewEntity::getStudentId, studentId);
        return mapper.selectOne(wrapper);
    }

    public List<CourseReviewEntity> listByCourseId(Integer courseId) {
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourseReviewEntity::getCourseId, courseId);
        wrapper.eq(CourseReviewEntity::getStatus, 1);
        wrapper.orderByDesc(CourseReviewEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public List<CourseReviewEntity> listByStudentId(Integer studentId) {
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourseReviewEntity::getStudentId, studentId);
        wrapper.eq(CourseReviewEntity::getStatus, 1);
        wrapper.orderByDesc(CourseReviewEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public int count(Integer courseId, Integer studentId) {
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(CourseReviewEntity::getCourseId, courseId);
        }
        if (studentId != null) {
            wrapper.eq(CourseReviewEntity::getStudentId, studentId);
        }
        wrapper.eq(CourseReviewEntity::getStatus, 1);
        return mapper.selectCount(wrapper).intValue();
    }

    public List<CourseReviewEntity> getPage(Integer index, Integer courseId, Integer studentId) {
        Page<CourseReviewEntity> page = new Page<>(index, PAGE_SIZE);
        LambdaQueryWrapper<CourseReviewEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(CourseReviewEntity::getCourseId, courseId);
        }
        if (studentId != null) {
            wrapper.eq(CourseReviewEntity::getStudentId, studentId);
        }
        wrapper.eq(CourseReviewEntity::getStatus, 1);
        wrapper.orderByDesc(CourseReviewEntity::getCreateTime);
        return mapper.selectPage(page, wrapper).getRecords();
    }
}


