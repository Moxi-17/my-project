<template>
  <div class="homework-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-edit" style="font-size: 26px;"> 作业管理</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="query-form">
        <el-row :gutter="20">
          <el-col :span="2">
            <el-button @click="create"><i class="iconfont icon-r-add" style="font-size: 18px;"> 创建作业</i></el-button>
          </el-col>
          <el-col :offset="15" :span="3">
            <el-button @click="query" type="primary">
              <i class="iconfont icon-r-find" style="font-size: 18px;"> 刷新</i>
            </el-button>
          </el-col>
        </el-row>
      </div>

      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="作业标题" prop="title" width="300" />
          <el-table-column label="课程名" prop="courseName" width="200" />
          <el-table-column label="截止时间" prop="deadline" width="180" />
          <el-table-column label="总分" prop="totalScore" width="100" />
          <el-table-column label="状态" width="120">
            <template slot-scope="scope">
              <el-tag v-if="new Date(scope.row.deadline) > new Date()" type="success">进行中</el-tag>
              <el-tag v-else type="danger">已截止</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" width="300px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="viewSubmit(scope.row)" type="primary" size="small">
                查看提交
              </el-button>
              <el-button @click="edit(scope.row)" type="success" size="small">
                编辑
              </el-button>
              <el-button @click="deleteItem(scope.row.id)" type="danger" size="small">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 创建/编辑对话框 -->
      <el-dialog :visible.sync="editing" :title="entityForm.id ? '编辑作业' : '创建作业'" width="60%">
        <el-form :model="entityForm" label-width="100px" ref="form">
          <el-form-item label="课程" prop="courseId" :rules="[{ required: true, message: '请选择课程' }]">
            <el-select v-model="entityForm.courseId" placeholder="请选择课程" filterable>
              <el-option
                v-for="course in courses"
                :key="course.id"
                :label="course.name"
                :value="course.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="作业标题" prop="title" :rules="[{ required: true, message: '请输入作业标题' }]">
            <el-input v-model="entityForm.title" placeholder="请输入作业标题" />
          </el-form-item>
          <el-form-item label="作业描述">
            <el-input
              v-model="entityForm.description"
              type="textarea"
              :rows="6"
              placeholder="请输入作业描述"
            />
          </el-form-item>
          <el-form-item label="截止时间" prop="deadline" :rules="[{ required: true, message: '请选择截止时间' }]">
            <el-date-picker
              v-model="entityForm.deadline"
              type="datetime"
              placeholder="选择截止时间"
              format="yyyy-MM-dd HH:mm"
              value-format="yyyy-MM-dd HH:mm:ss"
            />
          </el-form-item>
          <el-form-item label="总分" prop="totalScore" :rules="[{ required: true, message: '请输入总分' }]">
            <el-input-number v-model="entityForm.totalScore" :min="1" :max="1000" />
          </el-form-item>
        </el-form>
        <span class="dialog-footer" slot="footer">
          <el-button @click="editing = false">取 消</el-button>
          <el-button @click="save" type="primary">确 定</el-button>
        </span>
      </el-dialog>

      <!-- 提交记录对话框 -->
      <el-dialog :visible.sync="submitVisible" title="作业提交记录" width="80%">
        <el-table :data="submitList" stripe>
          <el-table-column label="学生姓名" prop="studentName" width="150" />
          <el-table-column label="提交内容" prop="content" show-overflow-tooltip />
          <el-table-column label="提交时间" prop="submitTime" width="180" />
          <el-table-column label="得分" prop="score" width="100">
            <template slot-scope="scope">
              <span v-if="scope.row.score !== null">{{ scope.row.score }}/{{ currentHomework.totalScore }}</span>
              <span v-else style="color: #999;">未评分</span>
            </template>
          </el-table-column>
          <el-table-column label="评语" prop="comment" show-overflow-tooltip />
          <el-table-column align="center" label="操作" width="200px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="gradeSubmit(scope.row)" type="primary" size="small">
                批改
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-dialog>

      <!-- 批改对话框 -->
      <el-dialog :visible.sync="gradeVisible" title="批改作业" width="60%">
        <el-form :model="gradeForm" label-width="100px">
          <el-form-item label="学生">
            <el-input :value="gradeForm.studentName" disabled />
          </el-form-item>
          <el-form-item label="提交内容">
            <el-input
              :value="gradeForm.content"
              type="textarea"
              :rows="6"
              disabled
            />
          </el-form-item>
          <el-form-item label="得分" prop="score" :rules="[{ required: true, message: '请输入得分' }]">
            <el-input-number
              v-model="gradeForm.score"
              :min="0"
              :max="currentHomework ? currentHomework.totalScore : 1000"
            />
            <span style="margin-left: 10px;">/ {{ currentHomework ? currentHomework.totalScore : 100 }}</span>
          </el-form-item>
          <el-form-item label="评语">
            <el-input
              v-model="gradeForm.comment"
              type="textarea"
              :rows="4"
              placeholder="请输入评语"
            />
          </el-form-item>
        </el-form>
        <span class="dialog-footer" slot="footer">
          <el-button @click="gradeVisible = false">取 消</el-button>
          <el-button @click="saveGrade" type="primary">确 定</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/homework";
import * as courseApi from "../../api/teacher/course";

export default {
  name: "TeacherHomework",
  data() {
    return {
      tableData: [],
      courses: [],
      editing: false,
      submitVisible: false,
      gradeVisible: false,
      entityForm: {},
      submitList: [],
      currentHomework: null,
      gradeForm: {}
    };
  },
  methods: {
    getList() {
      // 获取教师授课列表
      courseApi.list().then(courses => {
        this.courses = courses;
        // 获取所有课程的作业
        const teacherId = this.$store.state.status.userId;
        api.listByTeacherId(teacherId).then(homeworks => {
          // 为每个作业添加课程名称
          homeworks.forEach(hw => {
            const course = courses.find(c => c.id === hw.courseId);
            hw.courseName = course ? course.name : "";
          });
          this.tableData = homeworks.sort((a, b) => 
            new Date(b.createTime) - new Date(a.createTime)
          );
        });
      });
    },
    query() {
      this.getList();
    },
    create() {
      this.entityForm = {
        id: null,
        courseId: null,
        title: "",
        description: "",
        deadline: "",
        totalScore: 100,
        status: 1
      };
      this.editing = true;
    },
    edit(row) {
      this.entityForm = { ...row };
      // 转换截止时间格式
      if (this.entityForm.deadline) {
        this.entityForm.deadline = this.entityForm.deadline.replace("T", " ").substring(0, 19);
      }
      this.editing = true;
    },
    save() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.entityForm.id) {
            api.update(this.entityForm).then(() => {
              this.$message.success("更新成功");
              this.editing = false;
              this.getList();
            });
          } else {
            api.create(this.entityForm).then(() => {
              this.$message.success("创建成功");
              this.editing = false;
              this.getList();
            });
          }
        }
      });
    },
    deleteItem(id) {
      this.$confirm("确定要删除此作业吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        api.deleteItem(id).then(() => {
          this.$message.success("删除成功");
          this.getList();
        });
      });
    },
    viewSubmit(row) {
      this.currentHomework = row;
      api.listSubmitByHomeworkId(row.id).then(submits => {
        // 获取课程学生列表以匹配学生姓名
        if (submits.length > 0) {
          import("../../api/teacher/course").then(courseApi => {
            courseApi.getCourseStudents(row.courseId).then(students => {
              this.submitList = submits.map(s => {
                const student = students.find(st => st.studentId === s.studentId);
                return {
                  ...s,
                  studentName: student ? student.studentName : ("学生" + s.studentId)
                };
              });
            }).catch(() => {
              this.submitList = submits.map(s => ({
                ...s,
                studentName: "学生" + s.studentId
              }));
            });
          });
        } else {
          this.submitList = [];
        }
        this.submitVisible = true;
      });
    },
    gradeSubmit(row) {
      this.gradeForm = { ...row };
      this.gradeVisible = true;
    },
    saveGrade() {
      api.gradeSubmit(this.gradeForm).then(() => {
        this.$message.success("批改成功");
        this.gradeVisible = false;
        this.viewSubmit(this.currentHomework);
      });
    }
  },
  created() {
    this.getList();
  }
};
</script>

<style scoped>
.homework-wrap {
  padding: 20px;
}
.query-form {
  margin-bottom: 20px;
}
</style>

