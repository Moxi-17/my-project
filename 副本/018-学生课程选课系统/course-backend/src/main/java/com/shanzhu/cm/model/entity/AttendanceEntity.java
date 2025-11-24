package com.shanzhu.cm.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.util.Date;

@TableName("rc_attendance")
public class AttendanceEntity {
    public static final String ID = "attendance_id";
    public static final String COURSE_ID = "attendance_course_id";
    public static final String STUDENT_ID = "attendance_student_id";
    public static final String DATE = "attendance_date";
    public static final String TIME = "attendance_time";
    public static final String STATUS = "attendance_status";
    public static final String REMARK = "attendance_remark";
    public static final String CREATE_TIME = "attendance_create_time";

    @TableId(value = ID, type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "必须选择课程")
    @TableField(COURSE_ID)
    private Integer courseId;

    @NotNull(message = "必须选择学生")
    @TableField(STUDENT_ID)
    private Integer studentId;

    @NotNull(message = "考勤日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(DATE)
    private Date date;

    @NotNull(message = "上课时段不能为空")
    @Range(min = 1, max = 4, message = "上课时段值必须在1-4之间")
    @TableField(TIME)
    private Integer time;

    @NotNull(message = "考勤状态不能为空")
    @Range(min = 1, max = 4, message = "考勤状态值必须在1-4之间")
    @TableField(STATUS)
    private Integer status;

    @Length(max = 200, message = "备注长度不能超过200字符")
    @TableField(value = REMARK, updateStrategy = FieldStrategy.IGNORED)
    private String remark;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = CREATE_TIME, fill = FieldFill.INSERT)
    private Date createTime;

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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Integer getTime() {
        return time;
    }

    public void setTime(Integer time) {
        this.time = time;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "AttendanceEntity{" +
                "id=" + id +
                ", courseId=" + courseId +
                ", studentId=" + studentId +
                ", date=" + date +
                ", time=" + time +
                ", status=" + status +
                ", remark='" + remark + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}



