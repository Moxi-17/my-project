package com.shanzhu.cm.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.cm.dao.mapper.AttendanceMapper;
import com.shanzhu.cm.model.entity.AttendanceEntity;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public class AttendanceDAO extends BaseDAO {
    public static final int PAGE_SIZE = 20;
    private final AttendanceMapper mapper;

    public AttendanceDAO(AttendanceMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(AttendanceEntity entity) {
        return mapper.insert(entity);
    }

    public int delete(Integer id) {
        return mapper.deleteById(id);
    }

    public AttendanceEntity get(Integer id) {
        return mapper.selectById(id);
    }

    public int update(AttendanceEntity entity) {
        return mapper.updateById(entity);
    }

    public AttendanceEntity getByCourseStudentDateTime(Integer courseId, Integer studentId, Date date, Integer time) {
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AttendanceEntity::getCourseId, courseId);
        wrapper.eq(AttendanceEntity::getStudentId, studentId);
        wrapper.eq(AttendanceEntity::getDate, date);
        wrapper.eq(AttendanceEntity::getTime, time);
        return mapper.selectOne(wrapper);
    }

    public List<AttendanceEntity> listByCourseId(Integer courseId) {
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AttendanceEntity::getCourseId, courseId);
        wrapper.orderByDesc(AttendanceEntity::getDate);
        wrapper.orderByDesc(AttendanceEntity::getTime);
        return mapper.selectList(wrapper);
    }

    public List<AttendanceEntity> listByStudentId(Integer studentId) {
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AttendanceEntity::getStudentId, studentId);
        wrapper.orderByDesc(AttendanceEntity::getDate);
        wrapper.orderByDesc(AttendanceEntity::getTime);
        return mapper.selectList(wrapper);
    }

    public List<AttendanceEntity> listByCourseAndDate(Integer courseId, Date date) {
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AttendanceEntity::getCourseId, courseId);
        wrapper.eq(AttendanceEntity::getDate, date);
        wrapper.orderByAsc(AttendanceEntity::getTime);
        return mapper.selectList(wrapper);
    }

    public int count(Integer courseId, Integer studentId, Date date) {
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(AttendanceEntity::getCourseId, courseId);
        }
        if (studentId != null) {
            wrapper.eq(AttendanceEntity::getStudentId, studentId);
        }
        if (date != null) {
            wrapper.eq(AttendanceEntity::getDate, date);
        }
        return mapper.selectCount(wrapper).intValue();
    }

    public List<AttendanceEntity> getPage(Integer index, Integer courseId, Integer studentId, Date date) {
        Page<AttendanceEntity> page = new Page<>(index, PAGE_SIZE);
        LambdaQueryWrapper<AttendanceEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(AttendanceEntity::getCourseId, courseId);
        }
        if (studentId != null) {
            wrapper.eq(AttendanceEntity::getStudentId, studentId);
        }
        if (date != null) {
            wrapper.eq(AttendanceEntity::getDate, date);
        }
        wrapper.orderByDesc(AttendanceEntity::getDate);
        wrapper.orderByDesc(AttendanceEntity::getTime);
        return mapper.selectPage(page, wrapper).getRecords();
    }
}

