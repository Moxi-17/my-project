package com.shanzhu.cm.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shanzhu.cm.dao.mapper.AnnouncementMapper;
import com.shanzhu.cm.model.entity.AnnouncementEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnnouncementDAO extends BaseDAO {
    public static final int PAGE_SIZE = 20;
    private final AnnouncementMapper mapper;

    public AnnouncementDAO(AnnouncementMapper mapper) {
        this.mapper = mapper;
    }

    public int insert(AnnouncementEntity entity) {
        return mapper.insert(entity);
    }

    public int delete(Integer id) {
        return mapper.deleteById(id);
    }

    public AnnouncementEntity get(Integer id) {
        return mapper.selectById(id);
    }

    public int update(AnnouncementEntity entity) {
        return mapper.updateById(entity);
    }

    public List<AnnouncementEntity> list() {
        return mapper.selectList(new LambdaQueryWrapper<>());
    }

    public List<AnnouncementEntity> listByType(Integer type) {
        LambdaQueryWrapper<AnnouncementEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AnnouncementEntity::getType, type);
        wrapper.eq(AnnouncementEntity::getStatus, 1);
        wrapper.orderByDesc(AnnouncementEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public List<AnnouncementEntity> listByCourseId(Integer courseId) {
        LambdaQueryWrapper<AnnouncementEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AnnouncementEntity::getCourseId, courseId);
        wrapper.eq(AnnouncementEntity::getStatus, 1);
        wrapper.orderByDesc(AnnouncementEntity::getCreateTime);
        return mapper.selectList(wrapper);
    }

    public int count(Integer type, Integer courseId) {
        LambdaQueryWrapper<AnnouncementEntity> wrapper = new LambdaQueryWrapper<>();
        if (type != null) {
            wrapper.eq(AnnouncementEntity::getType, type);
        }
        if (courseId != null) {
            wrapper.eq(AnnouncementEntity::getCourseId, courseId);
        }
        wrapper.eq(AnnouncementEntity::getStatus, 1);
        return mapper.selectCount(wrapper).intValue();
    }

    public List<AnnouncementEntity> getPage(Integer index, Integer type, Integer courseId) {
        Page<AnnouncementEntity> page = new Page<>(index, PAGE_SIZE);
        LambdaQueryWrapper<AnnouncementEntity> wrapper = new LambdaQueryWrapper<>();
        if (type != null) {
            wrapper.eq(AnnouncementEntity::getType, type);
        }
        if (courseId != null) {
            wrapper.eq(AnnouncementEntity::getCourseId, courseId);
        }
        wrapper.eq(AnnouncementEntity::getStatus, 1);
        wrapper.orderByDesc(AnnouncementEntity::getCreateTime);
        return mapper.selectPage(page, wrapper).getRecords();
    }
}





