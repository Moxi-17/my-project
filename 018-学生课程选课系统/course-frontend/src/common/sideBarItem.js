import UserType from "./userType";
import Permission from "./permission";

let SideBarItem = {};

SideBarItem.items = [
  // 学生端菜单
  {
    icon: "iconfont icon-r-home",
    index: "/student",
    title: "首页",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-edit",
    index: "/student/course/select",
    title: "选课",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-yes",
    index: "/student/course",
    title: "已选课程管理",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-paper",
    index: "/student/timetable",
    title: "课表查询",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-find",
    index: "/student/score",
    title: "成绩查询",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-paper",
    index: "/student/announcement",
    title: "公告通知",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-edit",
    index: "/student/homework",
    title: "我的作业",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-find",
    index: "/student/attendance",
    title: "我的考勤",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-yes",
    index: "/student/course-review",
    title: "课程评价",
    userType: UserType.student,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-setting",
    index: "/student/info",
    title: "信息维护",
    userType: UserType.student,
    permission: Permission.no
  },
  // 教师端菜单
  {
    icon: "iconfont icon-r-home",
    index: "/teacher",
    title: "首页",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-find",
    index: "/teacher/course",
    title: "授课查询",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-paper",
    index: "/teacher/timetable",
    title: "教师课表",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-add",
    index: "/teacher/grade",
    title: "成绩录入",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-edit",
    index: "/teacher/homework",
    title: "作业管理",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-find",
    index: "/teacher/attendance",
    title: "考勤管理",
    userType: UserType.teacher,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-paper",
    index: "/teacher/announcement",
    title: "公告管理",
    userType: UserType.teacher,
    permission: Permission.no
  },
  // 管理员端菜单
  {
    icon: "iconfont icon-r-home",
    index: "/admin",
    title: "首页",
    userType: UserType.admin,
    permission: Permission.no
  },
  {
    icon: "iconfont icon-r-building",
    index: "/admin/department",
    title: "院系管理",
    userType: UserType.admin,
    permission: Permission.department
  },
  {
    icon: "iconfont icon-r-mark1",
    index: "/admin/major",
    title: "专业管理",
    userType: UserType.admin,
    permission: Permission.major
  },
  {
    icon: "iconfont icon-r-team",
    index: "/admin/class",
    title: "班级管理",
    userType: UserType.admin,
    permission: Permission.class
  },
  {
    icon: "iconfont icon-r-paper",
    index: "/admin/course",
    title: "课程管理",
    userType: UserType.admin,
    permission: Permission.course
  },
  {
    icon: "iconfont icon-r-edit",
    index: "/admin/student/course",
    title: "选课管理",
    userType: UserType.admin,
    permission: Permission.studentCourse
  },
  {
    icon: "iconfont icon-r-user2",
    index: "/admin/student",
    title: "学生管理",
    userType: UserType.admin,
    permission: Permission.student
  },
  {
    icon: "iconfont icon-r-user3",
    index: "/admin/teacher",
    title: "教师管理",
    userType: UserType.admin,
    permission: Permission.teacher
  },
  {
    icon: "iconfont icon-r-user1",
    index: "/admin/admin",
    title: "管理员管理",
    userType: UserType.admin,
    permission: Permission.admin
  }
];

export default SideBarItem;
