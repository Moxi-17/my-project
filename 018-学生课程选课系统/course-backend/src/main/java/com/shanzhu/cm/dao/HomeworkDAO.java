package com.shanzhu.cm.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.cm.dao.mapper.HomeworkMapper;
import com.shanzhu.cm.model.entity.HomeworkEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class HomeworkDAO extends BaseDAO {
    public static final int PAGE_SIZE = 20;
    private final HomeworkMapper mapper;

    public HomeworkDAO(HomeworkMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(HomeworkEntity entity) {
        return mapper.insert(entity);
    }

    public int delete(Integer id) {
        return mapper.deleteById(id);
    }

    public HomeworkEntity get(Integer id) {
        return mapper.selectById(id);
    }

    public int update(HomeworkEntity entity) {
        return mapper.updateById(entity);
    }

    public List<HomeworkEntity> listByCourseId(Integer courseId) {
        LambdaQueryWrapper<HomeworkEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HomeworkEntity::getCourseId, courseId);
        wrapper.orderByDesc(HomeworkEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public List<HomeworkEntity> listByTeacherId(Integer teacherId) {
        LambdaQueryWrapper<HomeworkEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HomeworkEntity::getTeacherId, teacherId);
        wrapper.orderByDesc(HomeworkEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public int count(Integer courseId, Integer teacherId) {
        LambdaQueryWrapper<HomeworkEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(HomeworkEntity::getCourseId, courseId);
        }
        if (teacherId != null) {
            wrapper.eq(HomeworkEntity::getTeacherId, teacherId);
        }
        return mapper.selectCount(wrapper).intValue();
    }

    public List<HomeworkEntity> getPage(Integer index, Integer courseId, Integer teacherId) {
        Page<HomeworkEntity> page = new Page<>(index, PAGE_SIZE);
        LambdaQueryWrapper<HomeworkEntity> wrapper = new LambdaQueryWrapper<>();
        if (courseId != null) {
            wrapper.eq(HomeworkEntity::getCourseId, courseId);
        }
        if (teacherId != null) {
            wrapper.eq(HomeworkEntity::getTeacherId, teacherId);
        }
        wrapper.orderByDesc(HomeworkEntity::getCreateTime);
        return mapper.selectPage(page, wrapper).getRecords();
    }
}





