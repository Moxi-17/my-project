package com.shanzhu.cm.service;

import com.shanzhu.cm.manager.AnnouncementManager;
import com.shanzhu.cm.model.entity.AnnouncementEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.stereotype.Service;

@Service
public class AnnouncementService extends BaseService {
    private final AnnouncementManager manager;

    public AnnouncementService(AnnouncementManager manager) {
        this.manager = manager;
    }

    public ResultVO get(Integer id) {
        AnnouncementEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("公告Id: " + id + "不存在!");
        }
        return result(entity);
    }

    public ResultVO create(AnnouncementEntity entity) {
        Integer userId = getUserId();
        if (userId == null) {
            return failedResult("用户未登录或登录状态已过期");
        }
        entity.setPublisherId(userId);
        // 设置发布人类型：1-学生 2-教师 3-管理员
        Integer userType = getUserType();
        if (userType != null) {
            entity.setPublisherType(userType);
        } else {
            // 默认设置为学生
            entity.setPublisherType(1);
        }
        // 设置默认状态为发布
        if (entity.getStatus() == null) {
            entity.setStatus(1);
        }
        manager.create(entity);
        return result("添加成功");
    }

    public ResultVO update(AnnouncementEntity entity) {
        AnnouncementEntity origin = manager.get(entity.getId());
        if (origin == null) {
            return failedResult("公告Id: " + entity.getId() + "不存在!");
        }
        // 只有发布人可以修改
        if (!origin.getPublisherId().equals(getUserId())) {
            return failedResult("无权修改此公告!");
        }
        manager.update(entity);
        return result("更新成功");
    }

    public ResultVO delete(Integer id) {
        AnnouncementEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("公告Id: " + id + "不存在!");
        }
        // 只有发布人可以删除
        if (!entity.getPublisherId().equals(getUserId())) {
            return failedResult("无权删除此公告!");
        }
        manager.delete(id);
        return result("删除成功");
    }

    public ResultVO list() {
        return result(manager.list());
    }

    public ResultVO listByType(Integer type) {
        return result(manager.listByType(type));
    }

    public ResultVO listByCourseId(Integer courseId) {
        return result(manager.listByCourseId(courseId));
    }

    public ResultVO getPageCount(Integer type, Integer courseId) {
        // 返回实际的总记录数，而不是页数
        return result(manager.getCount(type, courseId));
    }

    public ResultVO getPage(Integer index, Integer type, Integer courseId) {
        return result(manager.getPage(index, type, courseId));
    }
}

