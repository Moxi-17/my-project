package com.shanzhu.cm.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@TableName("rc_announcement")
public class AnnouncementEntity {
    public static final String ID = "announcement_id";
    public static final String TITLE = "announcement_title";
    public static final String CONTENT = "announcement_content";
    public static final String PUBLISHER_ID = "announcement_publisher_id";
    public static final String PUBLISHER_TYPE = "announcement_publisher_type";
    public static final String TYPE = "announcement_type";
    public static final String COURSE_ID = "announcement_course_id";
    public static final String STATUS = "announcement_status";
    public static final String CREATE_TIME = "announcement_create_time";
    public static final String UPDATE_TIME = "announcement_update_time";

    @TableId(value = ID, type = IdType.AUTO)
    private Integer id;

    @NotBlank(message = "公告标题不能为空")
    @Length(max = 100, message = "公告标题长度不能超过100字符")
    @TableField(TITLE)
    private String title;

    @NotBlank(message = "公告内容不能为空")
    @TableField(CONTENT)
    private String content;

    // publisherId 由后端自动设置，不需要验证
    @TableField(PUBLISHER_ID)
    private Integer publisherId;

    // publisherType 由后端自动设置，不需要验证
    @TableField(PUBLISHER_TYPE)
    private Integer publisherType;

    @NotNull(message = "公告类型不能为空")
    @Range(min = 1, max = 3, message = "公告类型值必须在1-3之间")
    @TableField(TYPE)
    private Integer type;

    @TableField(value = COURSE_ID, updateStrategy = FieldStrategy.IGNORED)
    private Integer courseId;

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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(Integer publisherId) {
        this.publisherId = publisherId;
    }

    public Integer getPublisherType() {
        return publisherType;
    }

    public void setPublisherType(Integer publisherType) {
        this.publisherType = publisherType;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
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
        return "AnnouncementEntity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", publisherId=" + publisherId +
                ", publisherType=" + publisherType +
                ", type=" + type +
                ", courseId=" + courseId +
                ", status=" + status +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}



