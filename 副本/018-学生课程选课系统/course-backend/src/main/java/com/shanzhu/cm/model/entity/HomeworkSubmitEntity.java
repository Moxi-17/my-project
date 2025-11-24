package com.shanzhu.cm.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.util.Date;

@TableName("rc_homework_submit")
public class HomeworkSubmitEntity {
    public static final String ID = "submit_id";
    public static final String HOMEWORK_ID = "submit_homework_id";
    public static final String STUDENT_ID = "submit_student_id";
    public static final String CONTENT = "submit_content";
    public static final String FILE = "submit_file";
    public static final String SCORE = "submit_score";
    public static final String COMMENT = "submit_comment";
    public static final String SUBMIT_TIME = "submit_time";
    public static final String STATUS = "submit_status";

    @TableId(value = ID, type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "必须选择作业")
    @TableField(HOMEWORK_ID)
    private Integer homeworkId;

    // studentId 由后端自动设置，不需要验证
    @TableField(STUDENT_ID)
    private Integer studentId;

    @TableField(value = CONTENT, updateStrategy = FieldStrategy.IGNORED)
    private String content;

    @Length(max = 255, message = "文件路径长度不能超过255字符")
    @TableField(value = FILE, updateStrategy = FieldStrategy.IGNORED)
    private String file;

    @Range(min = 0, max = 1000, message = "分数必须在0-1000之间")
    @TableField(value = SCORE, updateStrategy = FieldStrategy.IGNORED)
    private Integer score;

    @Length(max = 500, message = "评语长度不能超过500字符")
    @TableField(value = COMMENT, updateStrategy = FieldStrategy.IGNORED)
    private String comment;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = SUBMIT_TIME, fill = FieldFill.INSERT)
    private Date submitTime;

    @Range(min = 1, max = 2, message = "状态值必须在1-2之间")
    @TableField(STATUS)
    private Integer status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getHomeworkId() {
        return homeworkId;
    }

    public void setHomeworkId(Integer homeworkId) {
        this.homeworkId = homeworkId;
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

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getSubmitTime() {
        return submitTime;
    }

    public void setSubmitTime(Date submitTime) {
        this.submitTime = submitTime;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "HomeworkSubmitEntity{" +
                "id=" + id +
                ", homeworkId=" + homeworkId +
                ", studentId=" + studentId +
                ", content='" + content + '\'' +
                ", file='" + file + '\'' +
                ", score=" + score +
                ", comment='" + comment + '\'' +
                ", submitTime=" + submitTime +
                ", status=" + status +
                '}';
    }
}

