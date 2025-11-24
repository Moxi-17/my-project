package com.shanzhu.cm.manager;

import com.shanzhu.cm.dao.AnnouncementDAO;
import com.shanzhu.cm.model.entity.AnnouncementEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AnnouncementManager extends BaseManager {
    private final AnnouncementDAO announcementDAO;

    public AnnouncementManager(AnnouncementDAO announcementDAO) {
        this.announcementDAO = announcementDAO;
    }

    public AnnouncementEntity get(Integer id) {
        return announcementDAO.get(id);
    }

    public int create(AnnouncementEntity entity) {
        return announcementDAO.insert(entity);
    }

    public int update(AnnouncementEntity entity) {
        return announcementDAO.update(entity);
    }

    public int delete(Integer id) {
        return announcementDAO.delete(id);
    }

    public List<AnnouncementEntity> list() {
        return announcementDAO.list();
    }

    public List<AnnouncementEntity> listByType(Integer type) {
        return announcementDAO.listByType(type);
    }

    public List<AnnouncementEntity> listByCourseId(Integer courseId) {
        return announcementDAO.listByCourseId(courseId);
    }

    public int getPageCount(Integer type, Integer courseId) {
        int count = announcementDAO.count(type, courseId);
        return calcPageCount(count, AnnouncementDAO.PAGE_SIZE);
    }

    public int getCount(Integer type, Integer courseId) {
        return announcementDAO.count(type, courseId);
    }

    public List<AnnouncementEntity> getPage(Integer index, Integer type, Integer courseId) {
        return announcementDAO.getPage(index, type, courseId);
    }
}



