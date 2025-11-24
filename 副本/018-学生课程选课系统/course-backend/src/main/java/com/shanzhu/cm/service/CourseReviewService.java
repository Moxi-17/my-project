package com.shanzhu.cm.service;

import com.shanzhu.cm.manager.CourseReviewManager;
import com.shanzhu.cm.model.entity.CourseReviewEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.sql.SQLIntegrityConstraintViolationException;

@Service
public class CourseReviewService extends BaseService {
    private final CourseReviewManager manager;

    public CourseReviewService(CourseReviewManager manager) {
        this.manager = manager;
    }

    public ResultVO get(Integer id) {
        CourseReviewEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("评价Id: " + id + "不存在!");
        }
        return result(entity);
    }

    public ResultVO create(CourseReviewEntity entity) {
        try {
            // 验证必填字段
            if (entity.getCourseId() == null) {
                return failedResult("必须选择课程");
            }
            if (entity.getRating() == null) {
                return failedResult("评分不能为空");
            }
            if (entity.getRating() < 1 || entity.getRating() > 5) {
                return failedResult("评分必须在1-5之间");
            }
            if (entity.getContent() == null || entity.getContent().trim().isEmpty()) {
                return failedResult("评价内容不能为空");
            }
            
            Integer studentId = getUserId();
            if (studentId == null) {
                return failedResult("用户未登录或登录状态已过期");
            }
            entity.setStudentId(studentId);
            entity.setStatus(1); // 正常状态
            
            // 检查是否已经评价过（包括已删除的评价，因为数据库唯一约束不考虑状态）
            CourseReviewEntity existing = manager.getByCourseAndStudentAnyStatus(
                entity.getCourseId(), entity.getStudentId());
            if (existing != null) {
                if (existing.getStatus() == 1) {
                    return failedResult("该课程已经评价过了!");
                } else {
                    // 如果存在已删除的评价，更新它而不是创建新的
                    existing.setRating(entity.getRating());
                    existing.setContent(entity.getContent());
                    existing.setStatus(1); // 恢复为正常状态
                    manager.update(existing);
                    return result("评价成功");
                }
            }
            
            manager.create(entity);
            return result("评价成功");
        } catch (DataIntegrityViolationException e) {
            // 处理数据库唯一约束违反
            Throwable cause = e.getCause();
            if (cause instanceof SQLIntegrityConstraintViolationException) {
                String message = cause.getMessage();
                if (message != null && message.contains("idx_course_student")) {
                    return failedResult("该课程已经评价过了!");
                }
            }
            return failedResult("该课程已经评价过了!");
        } catch (RuntimeException e) {
            return failedResult(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return failedResult("创建评价失败: " + e.getMessage());
        }
    }

    public ResultVO update(CourseReviewEntity entity) {
        CourseReviewEntity origin = manager.get(entity.getId());
        if (origin == null) {
            return failedResult("评价Id: " + entity.getId() + "不存在!");
        }
        if (!origin.getStudentId().equals(getUserId())) {
            return failedResult("无权修改此评价!");
        }
        manager.update(entity);
        return result("更新成功");
    }

    public ResultVO delete(Integer id) {
        CourseReviewEntity entity = manager.get(id);
        if (entity == null) {
            return failedResult("评价Id: " + id + "不存在!");
        }
        if (!entity.getStudentId().equals(getUserId())) {
            return failedResult("无权删除此评价!");
        }
        // 软删除：设置状态为已删除
        entity.setStatus(2);
        manager.update(entity);
        return result("删除成功");
    }

    public ResultVO listByCourseId(Integer courseId) {
        return result(manager.listByCourseId(courseId));
    }

    public ResultVO listByStudentId(Integer studentId) {
        if (studentId == null) {
            return failedResult("学生ID不能为空");
        }
        try {
            return result(manager.listByStudentId(studentId));
        } catch (Exception e) {
            return failedResult("获取评价列表失败: " + e.getMessage());
        }
    }

    public ResultVO getPageCount(Integer courseId, Integer studentId) {
        return result(manager.getPageCount(courseId, studentId));
    }

    public ResultVO getPage(Integer index, Integer courseId, Integer studentId) {
        return result(manager.getPage(index, courseId, studentId));
    }
}

