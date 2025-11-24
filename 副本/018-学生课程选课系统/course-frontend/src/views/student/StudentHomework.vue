<template>
  <div class="homework-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-paper" style="font-size: 26px;"> 我的作业</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="作业标题" prop="title" width="300" />
          <el-table-column label="课程" prop="courseName" width="200" />
          <el-table-column label="截止时间" prop="deadline" width="180" />
          <el-table-column label="总分" prop="totalScore" width="100" />
          <el-table-column label="状态" width="120">
            <template slot-scope="scope">
              <el-tag v-if="new Date(scope.row.deadline) > new Date()" type="success">进行中</el-tag>
              <el-tag v-else type="danger">已截止</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" width="200px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="viewDetail(scope.row)" type="primary" size="small">
                查看
              </el-button>
              <el-button
                v-if="new Date(scope.row.deadline) > new Date()"
                @click="submitHomework(scope.row)"
                type="success"
                size="small"
              >
                提交
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 详情对话框 -->
      <el-dialog :visible.sync="detailVisible" title="作业详情" width="70%">
        <div v-if="currentHomework">
          <h2>{{ currentHomework.title }}</h2>
          <div style="margin: 20px 0; color: #666;">
            <span>截止时间：{{ currentHomework.deadline }}</span>
            <span style="margin-left: 20px;">总分：{{ currentHomework.totalScore }}分</span>
          </div>
          <div style="white-space: pre-wrap; line-height: 1.8; margin-bottom: 20px;">
            {{ currentHomework.description }}
          </div>
          <div v-if="currentSubmit">
            <h3>我的提交</h3>
            <div style="white-space: pre-wrap; line-height: 1.8;">
              {{ currentSubmit.content }}
            </div>
            <div v-if="currentSubmit.score !== null" style="margin-top: 20px;">
              <el-tag type="success">得分：{{ currentSubmit.score }}/{{ currentHomework.totalScore }}</el-tag>
              <div v-if="currentSubmit.comment" style="margin-top: 10px;">
                教师评语：{{ currentSubmit.comment }}
              </div>
            </div>
          </div>
        </div>
      </el-dialog>

      <!-- 提交作业对话框 -->
      <el-dialog :visible.sync="submitVisible" title="提交作业" width="70%">
        <el-form :model="submitForm" label-width="100px" ref="submitFormRef" :rules="submitRules">
          <el-form-item label="作业内容" prop="content">
            <el-input
              v-model="submitForm.content"
              type="textarea"
              :rows="10"
              placeholder="请输入作业内容"
            />
          </el-form-item>
          <el-form-item>
            <el-button @click="submitVisible = false">取消</el-button>
            <el-button @click="saveSubmit" type="primary">提交</el-button>
          </el-form-item>
        </el-form>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/homework";

export default {
  name: "StudentHomework",
  data() {
    return {
      tableData: [],
      detailVisible: false,
      submitVisible: false,
      currentHomework: null,
      currentSubmit: null,
      submitForm: {
        homeworkId: null,
        content: ""
      },
      submitRules: {
        content: [
          { required: true, message: "请输入作业内容", trigger: "blur" },
          { min: 1, message: "作业内容不能为空", trigger: "blur" }
        ]
      }
    };
  },
  methods: {
    getList() {
      // 获取学生已选课程
      import("../../api/student/course").then(courseApi => {
        courseApi.list().then(courses => {
          if (!courses || courses.length === 0) {
            this.tableData = [];
            return;
          }
          // 获取所有课程的作业
          const courseIds = courses.map(c => c.courseId).filter(id => id != null);
          if (courseIds.length === 0) {
            this.tableData = [];
            return;
          }
          // 获取每个课程的作业，捕获错误避免400错误影响其他请求
          const homeworkPromises = courseIds.map(courseId => 
            api.listByCourseId(courseId).then(res => {
              // 确保返回的是数组
              return Array.isArray(res) ? res : [];
            }).catch(err => {
              console.warn(`获取课程 ${courseId} 的作业失败:`, err);
              return [];
            })
          );
          Promise.all(homeworkPromises).then(results => {
            // 合并所有作业并添加课程名称
            const allHomeworks = [];
            results.forEach((homeworks, index) => {
              if (Array.isArray(homeworks)) {
                homeworks.forEach(hw => {
                  const course = courses.find(c => c.courseId === courseIds[index]);
                  if (course) {
                    allHomeworks.push({
                      ...hw,
                      courseName: course.courseName
                    });
                  }
                });
              }
            });
            this.tableData = allHomeworks.sort((a, b) => {
              const timeA = a.createTime ? new Date(a.createTime) : new Date(0);
              const timeB = b.createTime ? new Date(b.createTime) : new Date(0);
              return timeB - timeA;
            });
          }).catch(err => {
            console.error("获取作业列表失败:", err);
            this.$message.error("获取作业列表失败，请稍后重试");
            this.tableData = [];
          });
        }).catch(err => {
          console.error("获取课程列表失败:", err);
          this.$message.error("获取课程列表失败");
          this.tableData = [];
        });
      });
    },
    viewDetail(row) {
      api.get(row.id).then(res => {
        this.currentHomework = { ...res, courseName: row.courseName };
        // 获取提交记录
        api.listSubmitByStudentId(this.$store.state.status.userId).then(submits => {
          const submit = submits.find(s => s.homeworkId === row.id);
          this.currentSubmit = submit || null;
        });
        this.detailVisible = true;
      });
    },
    submitHomework(row) {
      if (!row || !row.id) {
        this.$message.error("作业信息错误，无法提交");
        return;
      }
      this.submitForm.homeworkId = row.id;
      this.submitForm.content = "";
      this.submitVisible = true;
      // 清除表单验证状态
      this.$nextTick(() => {
        if (this.$refs.submitFormRef) {
          this.$refs.submitFormRef.clearValidate();
        }
      });
    },
    saveSubmit() {
      // 验证必填字段
      if (!this.submitForm.homeworkId) {
        this.$message.error("作业ID不能为空，请重新选择作业");
        return;
      }
      
      // 表单验证
      this.$refs.submitFormRef.validate(valid => {
        if (valid) {
          api.createSubmit(this.submitForm).then(() => {
            this.$message.success("提交成功");
            this.submitVisible = false;
            // 重置表单
            this.$refs.submitFormRef.resetFields();
            // 刷新列表
            this.getList();
            if (this.currentHomework) {
              this.viewDetail(this.currentHomework);
            }
          }).catch(err => {
            console.error("提交作业失败:", err);
            const errorMsg = err.response?.data?.message || err.message || "提交失败，请稍后重试";
            this.$message.error(errorMsg);
          });
        } else {
          this.$message.warning("请填写完整的作业内容");
        }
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
</style>

