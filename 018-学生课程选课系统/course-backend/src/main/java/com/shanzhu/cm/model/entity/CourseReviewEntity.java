package com.shanzhu.cm.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@TableName("rc_course_review")
public class CourseReviewEntity {
    public static final String ID = "review_id";
    public static final String COURSE_ID = "review_course_id";
    public static final String STUDENT_ID = "review_student_id";
    public static final String CONTENT = "review_content";
    public static final String RATING = "review_rating";
    public static final String STATUS = "review_status";
    public static final String CREATE_TIME = "review_create_time";
    public static final String UPDATE_TIME = "review_update_time";

    @TableId(value = ID, type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "必须选择课程")
    @TableField(COURSE_ID)
    private Integer courseId;

    // studentId 由后端自动设置，不需要验证
    @TableField(STUDENT_ID)
    private Integer studentId;

    @NotBlank(message = "评价内容不能为空")
    @TableField(CONTENT)
    private String content;

    @NotNull(message = "评分不能为空")
    @Range(min = 1, max = 5, message = "评分必须在1-5之间")
    @TableField(RATING)
    private Integer rating;

    @Range(min = 1, max = 2, message = "状态值必须在1-2之间")
    @TableField(STATUS)
    private Integer status;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = CREATE_TIME, fill = FieldFill.INSERT)
    private Date createTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = UPDATE_TIME, fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "CourseReviewEntity{" +
                "id=" + id +
                ", courseId=" + courseId +
                ", studentId=" + studentId +
                ", content='" + content + '\'' +
                ", rating=" + rating +
                ", status=" + status +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}

