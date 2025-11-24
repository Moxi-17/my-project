package com.shanzhu.cm.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.cm.dao.mapper.HomeworkSubmitMapper;
import com.shanzhu.cm.model.entity.HomeworkSubmitEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class HomeworkSubmitDAO extends BaseDAO {
    public static final int PAGE_SIZE = 20;
    private final HomeworkSubmitMapper mapper;

    public HomeworkSubmitDAO(HomeworkSubmitMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(HomeworkSubmitEntity entity) {
        return mapper.insert(entity);
    }

    public int delete(Integer id) {
        return mapper.deleteById(id);
    }

    public HomeworkSubmitEntity get(Integer id) {
        return mapper.selectById(id);
    }

    public int update(HomeworkSubmitEntity entity) {
        return mapper.updateById(entity);
    }

    public HomeworkSubmitEntity getByHomeworkAndStudent(Integer homeworkId, Integer studentId) {
        LambdaQueryWrapper<HomeworkSubmitEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HomeworkSubmitEntity::getHomeworkId, homeworkId);
        wrapper.eq(HomeworkSubmitEntity::getStudentId, studentId);
        return mapper.selectOne(wrapper);
    }

    public List<HomeworkSubmitEntity> listByHomeworkId(Integer homeworkId) {
        LambdaQueryWrapper<HomeworkSubmitEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HomeworkSubmitEntity::getHomeworkId, homeworkId);
        wrapper.orderByDesc(HomeworkSubmitEntity::getSubmitTime);
        return mapper.selectList(wrapper);
    }

    public List<HomeworkSubmitEntity> listByStudentId(Integer studentId) {
        LambdaQueryWrapper<HomeworkSubmitEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HomeworkSubmitEntity::getStudentId, studentId);
        wrapper.orderByDesc(HomeworkSubmitEntity::getSubmitTime);
        return mapper.selectList(wrapper);
    }

    public int count(Integer homeworkId, Integer studentId) {
        LambdaQueryWrapper<HomeworkSubmitEntity> wrapper = new LambdaQueryWrapper<>();
        if (homeworkId != null) {
            wrapper.eq(HomeworkSubmitEntity::getHomeworkId, homeworkId);
        }
        if (studentId != null) {
            wrapper.eq(HomeworkSubmitEntity::getStudentId, studentId);
        }
        return mapper.selectCount(wrapper).intValue();
    }

    public List<HomeworkSubmitEntity> getPage(Integer index, Integer homeworkId, Integer studentId) {
        Page<HomeworkSubmitEntity> page = new Page<>(index, PAGE_SIZE);
        LambdaQueryWrapper<HomeworkSubmitEntity> wrapper = new LambdaQueryWrapper<>();
        if (homeworkId != null) {
            wrapper.eq(HomeworkSubmitEntity::getHomeworkId, homeworkId);
        }
        if (studentId != null) {
            wrapper.eq(HomeworkSubmitEntity::getStudentId, studentId);
        }
        wrapper.orderByDesc(HomeworkSubmitEntity::getSubmitTime);
        return mapper.selectPage(page, wrapper).getRecords();
    }
}





