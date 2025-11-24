package com.shanzhu.cm.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@TableName("rc_homework")
public class HomeworkEntity {
    public static final String ID = "homework_id";
    public static final String COURSE_ID = "homework_course_id";
    public static final String TITLE = "homework_title";
    public static final String DESCRIPTION = "homework_description";
    public static final String TEACHER_ID = "homework_teacher_id";
    public static final String DEADLINE = "homework_deadline";
    public static final String TOTAL_SCORE = "homework_total_score";
    public static final String CREATE_TIME = "homework_create_time";
    public static final String STATUS = "homework_status";

    @TableId(value = ID, type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "必须选择课程")
    @TableField(COURSE_ID)
    private Integer courseId;

    @NotBlank(message = "作业标题不能为空")
    @Length(max = 100, message = "作业标题长度不能超过100字符")
    @TableField(TITLE)
    private String title;

    @TableField(value = DESCRIPTION, updateStrategy = FieldStrategy.IGNORED)
    private String description;

    // teacherId 由后端自动设置，不需要验证
    @TableField(TEACHER_ID)
    private Integer teacherId;

    @NotNull(message = "截止时间不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    @TableField(DEADLINE)
    private Date deadline;

    @NotNull(message = "总分不能为空")
    @Range(min = 1, max = 1000, message = "总分必须在1-1000之间")
    @TableField(TOTAL_SCORE)
    private Integer totalScore;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = CREATE_TIME, fill = FieldFill.INSERT)
    private Date createTime;

    @Range(min = 1, max = 2, message = "状态值必须在1-2之间")
    @TableField(STATUS)
    private Integer status;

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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public Integer getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Integer totalScore) {
        this.totalScore = totalScore;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "HomeworkEntity{" +
                "id=" + id +
                ", courseId=" + courseId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", teacherId=" + teacherId +
                ", deadline=" + deadline +
                ", totalScore=" + totalScore +
                ", createTime=" + createTime +
                ", status=" + status +
                '}';
    }
}


