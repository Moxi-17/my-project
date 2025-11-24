/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80019
 Source Host           : localhost:3306
 Source Schema         : course_manager

 Target Server Type    : MySQL
 Target Server Version : 80019
 File Encoding         : 65001

 Date: 30/07/2023 14:17:40
*/

SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for rc_admin
-- ----------------------------
DROP TABLE IF EXISTS `rc_admin`;
CREATE TABLE `rc_admin`  (
  `admin_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `admin_username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `admin_password` char(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `admin_privilege` int(0) NOT NULL,
  PRIMARY KEY (`admin_id`) USING BTREE,
  UNIQUE INDEX `idx_admin_username`(`admin_username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_admin
-- ----------------------------
INSERT INTO `rc_admin` VALUES (1, 'admin', '123456', 255);

-- ----------------------------
-- Table structure for rc_class
-- ----------------------------
DROP TABLE IF EXISTS `rc_class`;
CREATE TABLE `rc_class`  (
  `class_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `class_major_id` int(0) UNSIGNED NOT NULL,
  `class_grade` int(0) UNSIGNED NOT NULL,
  `class_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`class_id`) USING BTREE,
  INDEX `fk_major_id`(`class_major_id`) USING BTREE,
  INDEX `idx_class_name`(`class_name`) USING BTREE,
  CONSTRAINT `rc_class_ibfk_1` FOREIGN KEY (`class_major_id`) REFERENCES `rc_major` (`major_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_class
-- ----------------------------
INSERT INTO `rc_class` VALUES (1, 1, 2023, '计科2301班');

-- ----------------------------
-- Table structure for rc_course
-- ----------------------------
DROP TABLE IF EXISTS `rc_course`;
CREATE TABLE `rc_course`  (
  `course_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `course_teacher_id` int(0) UNSIGNED NOT NULL,
  `course_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `course_grade` int(0) UNSIGNED NOT NULL,
  `course_time` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `course_location` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `course_credit` int(0) UNSIGNED NOT NULL,
  `course_selected_count` int(0) UNSIGNED NOT NULL DEFAULT 0,
  `course_max_size` int(0) UNSIGNED NOT NULL,
  `course_exam_date` datetime NULL DEFAULT NULL,
  `course_exam_location` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `course_type` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '课程类型：必修/选修/通识',
  `course_description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '课程简介',
  `course_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-开放选课 2-已满 3-已结束',
  `course_create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `course_semester` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '学期，如：2023-2024-1',
  PRIMARY KEY (`course_id`) USING BTREE,
  INDEX `fk_course_teacher_id`(`course_teacher_id`) USING BTREE,
  INDEX `idx_course_name`(`course_name`) USING BTREE,
  CONSTRAINT `rc_course_ibfk_1` FOREIGN KEY (`course_teacher_id`) REFERENCES `rc_teacher` (`teacher_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_course
-- ----------------------------
INSERT INTO `rc_course` VALUES (9, 1, 'Java程序设计', 2023, '2-2-2', '第一教学楼201', 2, 1, 50, NULL, '第一教学楼201', '必修', 'Java程序设计基础课程', 1, '2023-07-30 14:00:00', '2023-2024-1');
INSERT INTO `rc_course` VALUES (10, 1, '计算机组成原理', 2023, '3-5-2', '第二教学楼502', 2, 1, 50, NULL, '第二教学楼502', '必修', '计算机硬件组成原理', 1, '2023-07-30 14:00:00', '2023-2024-1');
INSERT INTO `rc_course` VALUES (11, 1, '计算机网络', 2023, '5-3-2', '第一教学楼202', 2, 1, 50, NULL, '第一教学楼202', '必修', '计算机网络基础', 1, '2023-07-30 14:00:00', '2023-2024-1');

-- ----------------------------
-- Table structure for rc_department
-- ----------------------------
DROP TABLE IF EXISTS `rc_department`;
CREATE TABLE `rc_department`  (
  `department_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `department_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`department_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 44 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_department
-- ----------------------------
INSERT INTO `rc_department` VALUES (1, '计算机系');
INSERT INTO `rc_department` VALUES (2, '数学系');
INSERT INTO `rc_department` VALUES (3, '物理系');
INSERT INTO `rc_department` VALUES (4, '化学系');

-- ----------------------------
-- Table structure for rc_major
-- ----------------------------
DROP TABLE IF EXISTS `rc_major`;
CREATE TABLE `rc_major`  (
  `major_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `major_department_id` int(0) UNSIGNED NOT NULL,
  `major_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`major_id`) USING BTREE,
  INDEX `fk_major_department_id`(`major_department_id`) USING BTREE,
  INDEX `idx_major_name`(`major_name`) USING BTREE,
  CONSTRAINT `rc_major_ibfk_1` FOREIGN KEY (`major_department_id`) REFERENCES `rc_department` (`department_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 46 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_major
-- ----------------------------
INSERT INTO `rc_major` VALUES (1, 1, '计算机科学与技术');
INSERT INTO `rc_major` VALUES (2, 1, '软件工程');
INSERT INTO `rc_major` VALUES (3, 1, '信息工程');
INSERT INTO `rc_major` VALUES (4, 2, '应用数学');
INSERT INTO `rc_major` VALUES (5, 2, '数学师范');

-- ----------------------------
-- Table structure for rc_student
-- ----------------------------
DROP TABLE IF EXISTS `rc_student`;
CREATE TABLE `rc_student`  (
  `student_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `student_class_id` int(0) UNSIGNED NOT NULL,
  `student_number` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `student_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `student_password` char(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `student_email` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `student_birthday` datetime NULL DEFAULT NULL,
  `student_sex` tinyint(0) UNSIGNED NOT NULL,
  `student_last_login_time` datetime NULL DEFAULT NULL,
  `student_phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `student_address` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `student_enrollment_date` datetime NULL DEFAULT NULL,
  `student_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-在校 2-休学 3-毕业 4-退学',
  `student_avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`student_id`) USING BTREE,
  UNIQUE INDEX `idx_student_number`(`student_number`) USING BTREE,
  INDEX `fk_student_class_id`(`student_class_id`) USING BTREE,
  INDEX `idx_student_name`(`student_name`) USING BTREE,
  CONSTRAINT `rc_student_ibfk_1` FOREIGN KEY (`student_class_id`) REFERENCES `rc_class` (`class_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_student
-- ----------------------------
INSERT INTO `rc_student` VALUES (1, 1, '202307300101', '李四', '123456', '123@qq.com', '1998-08-19 00:00:00', 0, '2023-07-30 12:02:32', '13800138000', '北京市朝阳区', '2023-09-01 00:00:00', 1, NULL);

-- ----------------------------
-- Table structure for rc_student_course
-- ----------------------------
DROP TABLE IF EXISTS `rc_student_course`;
CREATE TABLE `rc_student_course`  (
  `sc_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `sc_student_id` int(0) UNSIGNED NOT NULL,
  `sc_course_id` int(0) UNSIGNED NOT NULL,
  `sc_daily_score` int(0) UNSIGNED NULL DEFAULT NULL,
  `sc_exam_score` int(0) UNSIGNED NULL DEFAULT NULL,
  `sc_score` int(0) UNSIGNED NULL DEFAULT NULL,
  `sc_select_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '选课时间',
  `sc_drop_time` datetime NULL DEFAULT NULL COMMENT '退课时间',
  `sc_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-已选 2-已退',
  PRIMARY KEY (`sc_id`) USING BTREE,
  INDEX `fk_sc_course_id`(`sc_course_id`) USING BTREE,
  INDEX `fk_sc_student_id`(`sc_student_id`) USING BTREE,
  CONSTRAINT `rc_student_course_ibfk_1` FOREIGN KEY (`sc_course_id`) REFERENCES `rc_course` (`course_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `rc_student_course_ibfk_2` FOREIGN KEY (`sc_student_id`) REFERENCES `rc_student` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_student_course
-- ----------------------------
INSERT INTO `rc_student_course` VALUES (23, 1, 9, 40, 55, 95, '2023-07-30 10:00:00', NULL, 1);
INSERT INTO `rc_student_course` VALUES (24, 1, 10, NULL, NULL, NULL, '2023-07-30 10:00:00', NULL, 1);
INSERT INTO `rc_student_course` VALUES (25, 1, 11, NULL, NULL, NULL, '2023-07-30 10:00:00', NULL, 1);

-- ----------------------------
-- Table structure for rc_teacher
-- ----------------------------
DROP TABLE IF EXISTS `rc_teacher`;
CREATE TABLE `rc_teacher`  (
  `teacher_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `teacher_department_id` int(0) UNSIGNED NOT NULL,
  `teacher_number` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `teacher_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `teacher_password` char(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `teacher_title` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '职称',
  `teacher_phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `teacher_email` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `teacher_hire_date` datetime NULL DEFAULT NULL COMMENT '入职时间',
  `teacher_birthday` datetime NULL DEFAULT NULL,
  `teacher_sex` tinyint(0) UNSIGNED NULL DEFAULT NULL COMMENT '0-女 1-男',
  `teacher_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-在职 2-离职 3-退休',
  PRIMARY KEY (`teacher_id`) USING BTREE,
  UNIQUE INDEX `idx_teacher_number`(`teacher_number`) USING BTREE,
  INDEX `fk_teacher_department_id`(`teacher_department_id`) USING BTREE,
  CONSTRAINT `rc_teacher_ibfk_1` FOREIGN KEY (`teacher_department_id`) REFERENCES `rc_department` (`department_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of rc_teacher
-- ----------------------------
INSERT INTO `rc_teacher` VALUES (1, 1, '202307300201', '张三', '123456', '副教授', '13900139000', 'zhangsan@university.edu.cn', '2020-09-01 00:00:00', '1980-05-15 00:00:00', 1, 1);

-- ----------------------------
-- Table structure for rc_announcement
-- ----------------------------
DROP TABLE IF EXISTS `rc_announcement`;
CREATE TABLE `rc_announcement`  (
  `announcement_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `announcement_title` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `announcement_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `announcement_publisher_id` int(0) UNSIGNED NOT NULL COMMENT '发布人ID',
  `announcement_publisher_type` tinyint(0) UNSIGNED NOT NULL COMMENT '发布人类型：1-管理员 2-教师 3-学生',
  `announcement_type` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '公告类型：1-系统公告 2-课程公告 3-选课公告',
  `announcement_course_id` int(0) UNSIGNED NULL DEFAULT NULL COMMENT '关联课程ID，NULL表示全校公告',
  `announcement_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-发布 2-撤销',
  `announcement_create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `announcement_update_time` datetime NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`announcement_id`) USING BTREE,
  INDEX `idx_announcement_type`(`announcement_type`) USING BTREE,
  INDEX `idx_announcement_course_id`(`announcement_course_id`) USING BTREE,
  INDEX `idx_announcement_create_time`(`announcement_create_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for rc_homework
-- ----------------------------
DROP TABLE IF EXISTS `rc_homework`;
CREATE TABLE `rc_homework`  (
  `homework_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `homework_course_id` int(0) UNSIGNED NOT NULL,
  `homework_title` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `homework_description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `homework_teacher_id` int(0) UNSIGNED NOT NULL,
  `homework_deadline` datetime NOT NULL,
  `homework_total_score` int(0) UNSIGNED NOT NULL DEFAULT 100,
  `homework_create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `homework_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-进行中 2-已截止',
  PRIMARY KEY (`homework_id`) USING BTREE,
  INDEX `fk_homework_course_id`(`homework_course_id`) USING BTREE,
  INDEX `fk_homework_teacher_id`(`homework_teacher_id`) USING BTREE,
  INDEX `idx_homework_deadline`(`homework_deadline`) USING BTREE,
  CONSTRAINT `rc_homework_ibfk_1` FOREIGN KEY (`homework_course_id`) REFERENCES `rc_course` (`course_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `rc_homework_ibfk_2` FOREIGN KEY (`homework_teacher_id`) REFERENCES `rc_teacher` (`teacher_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for rc_homework_submit
-- ----------------------------
DROP TABLE IF EXISTS `rc_homework_submit`;
CREATE TABLE `rc_homework_submit`  (
  `submit_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `submit_homework_id` int(0) UNSIGNED NOT NULL,
  `submit_student_id` int(0) UNSIGNED NOT NULL,
  `submit_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `submit_file` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '提交文件路径',
  `submit_score` int(0) UNSIGNED NULL DEFAULT NULL,
  `submit_comment` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '教师评语',
  `submit_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `submit_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-已提交 2-已批改',
  PRIMARY KEY (`submit_id`) USING BTREE,
  INDEX `fk_submit_homework_id`(`submit_homework_id`) USING BTREE,
  INDEX `fk_submit_student_id`(`submit_student_id`) USING BTREE,
  UNIQUE INDEX `idx_homework_student`(`submit_homework_id`, `submit_student_id`) USING BTREE,
  CONSTRAINT `rc_homework_submit_ibfk_1` FOREIGN KEY (`submit_homework_id`) REFERENCES `rc_homework` (`homework_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `rc_homework_submit_ibfk_2` FOREIGN KEY (`submit_student_id`) REFERENCES `rc_student` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for rc_attendance
-- ----------------------------
DROP TABLE IF EXISTS `rc_attendance`;
CREATE TABLE `rc_attendance`  (
  `attendance_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `attendance_course_id` int(0) UNSIGNED NOT NULL,
  `attendance_student_id` int(0) UNSIGNED NOT NULL,
  `attendance_date` date NOT NULL,
  `attendance_time` tinyint(0) UNSIGNED NOT NULL COMMENT '上课时段：1-第1-2节 2-第3-4节 3-第5-6节 4-第7-8节',
  `attendance_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-正常 2-迟到 3-早退 4-缺席',
  `attendance_remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `attendance_create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`attendance_id`) USING BTREE,
  INDEX `fk_attendance_course_id`(`attendance_course_id`) USING BTREE,
  INDEX `fk_attendance_student_id`(`attendance_student_id`) USING BTREE,
  INDEX `idx_attendance_date`(`attendance_date`) USING BTREE,
  UNIQUE INDEX `idx_attendance_unique`(`attendance_course_id`, `attendance_student_id`, `attendance_date`, `attendance_time`) USING BTREE,
  CONSTRAINT `rc_attendance_ibfk_1` FOREIGN KEY (`attendance_course_id`) REFERENCES `rc_course` (`course_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `rc_attendance_ibfk_2` FOREIGN KEY (`attendance_student_id`) REFERENCES `rc_student` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for rc_course_review
-- ----------------------------
DROP TABLE IF EXISTS `rc_course_review`;
CREATE TABLE `rc_course_review`  (
  `review_id` int(0) UNSIGNED NOT NULL AUTO_INCREMENT,
  `review_course_id` int(0) UNSIGNED NOT NULL,
  `review_student_id` int(0) UNSIGNED NOT NULL,
  `review_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `review_rating` tinyint(0) UNSIGNED NOT NULL COMMENT '评分：1-5分',
  `review_status` tinyint(0) UNSIGNED NOT NULL DEFAULT 1 COMMENT '1-正常 2-已删除',
  `review_create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `review_update_time` datetime NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`review_id`) USING BTREE,
  INDEX `fk_review_course_id`(`review_course_id`) USING BTREE,
  INDEX `fk_review_student_id`(`review_student_id`) USING BTREE,
  UNIQUE INDEX `idx_course_student`(`review_course_id`, `review_student_id`) USING BTREE,
  CONSTRAINT `rc_course_review_ibfk_1` FOREIGN KEY (`review_course_id`) REFERENCES `rc_course` (`course_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `rc_course_review_ibfk_2` FOREIGN KEY (`review_student_id`) REFERENCES `rc_student` (`student_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
