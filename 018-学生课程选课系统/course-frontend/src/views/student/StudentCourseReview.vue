<template>
  <div class="review-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-yes" style="font-size: 26px;"> 课程评价</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="课程名" prop="courseName" width="250" />
          <el-table-column label="评价内容" prop="content" show-overflow-tooltip />
          <el-table-column label="评分" prop="rating" width="100">
            <template slot-scope="scope">
              <el-rate v-model="scope.row.rating" disabled show-score />
            </template>
          </el-table-column>
          <el-table-column label="评价时间" prop="createTime" width="180" />
          <el-table-column align="center" label="操作" width="200px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="edit(scope.row)" type="primary" size="small">
                编辑
              </el-button>
              <el-button @click="deleteItem(scope.row.id)" type="danger" size="small">
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="query-form" style="margin-top: 30px;">
        <el-card>
          <div slot="header">
            <span>添加课程评价</span>
          </div>
          <el-form :model="reviewForm" label-width="100px" ref="reviewFormRef">
            <el-form-item label="选择课程" prop="courseId" :rules="[{ required: true, message: '请选择课程', trigger: 'change', type: 'number' }]">
              <el-select 
                v-model="reviewForm.courseId" 
                placeholder="请选择课程" 
                filterable 
                clearable
                @change="handleCourseChange"
              >
                <el-option
                  v-for="course in availableCourses"
                  :key="course.courseId"
                  :label="course.courseName"
                  :value="course.courseId"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="评分" prop="rating" :rules="[{ required: true, message: '请选择评分', trigger: 'change', type: 'number' }]">
              <el-rate v-model="reviewForm.rating" :max="5" show-score />
            </el-form-item>
            <el-form-item label="评价内容" prop="content" :rules="[{ required: true, message: '请输入评价内容', trigger: 'blur' }]">
              <el-input
                v-model="reviewForm.content"
                type="textarea"
                :rows="6"
                placeholder="请输入您的评价"
              />
            </el-form-item>
            <el-form-item>
              <el-button @click="resetForm">重置</el-button>
              <el-button @click="saveReview" type="primary">提交评价</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>

      <!-- 编辑对话框 -->
      <el-dialog :visible.sync="editing" title="编辑评价" width="60%">
        <el-form :model="reviewForm" label-width="100px" ref="editForm">
          <el-form-item label="评分" prop="rating" :rules="[{ required: true, message: '请选择评分' }]">
            <el-rate v-model="reviewForm.rating" show-score />
          </el-form-item>
          <el-form-item label="评价内容" prop="content" :rules="[{ required: true, message: '请输入评价内容' }]">
            <el-input
              v-model="reviewForm.content"
              type="textarea"
              :rows="6"
              placeholder="请输入您的评价"
            />
          </el-form-item>
        </el-form>
        <span class="dialog-footer" slot="footer">
          <el-button @click="editing = false">取 消</el-button>
          <el-button @click="updateReview" type="primary">确 定</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/courseReview";
import * as courseApi from "../../api/student/course";

export default {
  name: "StudentCourseReview",
  data() {
    return {
      tableData: [],
      availableCourses: [],
      editing: false,
      reviewForm: {
        id: null,
        courseId: null,
        rating: 5,
        content: ""
      }
    };
  },
  methods: {
    getList() {
      const studentId = this.$store.state.status.userId;
      if (!studentId) {
        this.$message.error("用户未登录，请重新登录");
        this.tableData = [];
        return;
      }
      api.listByStudentId(studentId).then(reviews => {
        // 确保返回的是数组
        const reviewList = Array.isArray(reviews) ? reviews : [];
        // 获取课程名称
        courseApi.list().then(courses => {
          // 确保返回的是数组
          const courseList = Array.isArray(courses) ? courses : [];
          reviewList.forEach(review => {
            const course = courseList.find(c => c.courseId === review.courseId);
            review.courseName = course ? course.courseName : "";
          });
          this.tableData = reviewList;
          // 获取已评价的课程ID，用于过滤可用课程
          const reviewedCourseIds = reviewList.map(r => r.courseId).filter(id => id != null);
          this.availableCourses = courseList
            .filter(c => c.courseId != null && !reviewedCourseIds.includes(c.courseId))
            .map(c => ({
              courseId: c.courseId,
              courseName: c.courseName
            }));
        }).catch(err => {
          console.error("获取课程列表失败:", err);
          this.tableData = reviewList;
          this.availableCourses = [];
        });
      }).catch(err => {
        console.error("获取评价列表失败:", err);
        const errorMsg = err.response?.data?.message || err.message || "获取评价列表失败";
        this.$message.error(errorMsg);
        this.tableData = [];
        // 即使获取评价失败，也尝试获取课程列表
        courseApi.list().then(courses => {
          const courseList = Array.isArray(courses) ? courses : [];
          this.availableCourses = courseList
            .filter(c => c.courseId != null)
            .map(c => ({
              courseId: c.courseId,
              courseName: c.courseName
            }));
        }).catch(courseErr => {
          console.error("获取课程列表失败:", courseErr);
          this.availableCourses = [];
        });
      });
    },
    saveReview() {
      this.$refs.reviewFormRef.validate(valid => {
        if (valid) {
          // 验证必填字段
          if (!this.reviewForm.courseId || this.reviewForm.courseId === null || this.reviewForm.courseId === undefined) {
            this.$message.error("请选择课程");
            return;
          }
          if (!this.reviewForm.rating || this.reviewForm.rating === null || this.reviewForm.rating === undefined || this.reviewForm.rating < 1 || this.reviewForm.rating > 5) {
            this.$message.error("请选择有效的评分（1-5星）");
            return;
          }
          if (!this.reviewForm.content || this.reviewForm.content.trim() === "") {
            this.$message.warning("请输入评价内容");
            return;
          }
          
          // 确保数据类型正确
          const submitData = {
            courseId: Number(this.reviewForm.courseId),
            rating: Number(this.reviewForm.rating),
            content: String(this.reviewForm.content).trim()
          };
          
          // 再次验证
          if (!submitData.courseId || submitData.courseId <= 0) {
            this.$message.error("课程ID无效");
            return;
          }
          if (!submitData.rating || submitData.rating < 1 || submitData.rating > 5) {
            this.$message.error("评分无效");
            return;
          }
          if (!submitData.content || submitData.content.length === 0) {
            this.$message.warning("评价内容不能为空");
            return;
          }
          
          api.create(submitData).then(() => {
            this.$message.success("评价成功");
            this.resetForm();
            this.getList();
          }).catch(err => {
            console.error("提交评价失败:", err);
            const errorMsg = err.response?.data?.message || err.message || "提交评价失败，请稍后重试";
            this.$message.error(errorMsg);
          });
        } else {
          this.$message.warning("请完整填写评价信息");
        }
      });
    },
    edit(row) {
      this.reviewForm = {
        id: row.id,
        courseId: row.courseId,
        rating: row.rating,
        content: row.content
      };
      this.editing = true;
    },
    updateReview() {
      this.$refs.editForm.validate(valid => {
        if (valid) {
          // 验证必填字段
          if (!this.reviewForm.rating || this.reviewForm.rating < 1 || this.reviewForm.rating > 5) {
            this.$message.error("请选择有效的评分（1-5星）");
            return;
          }
          if (!this.reviewForm.content || this.reviewForm.content.trim() === "") {
            this.$message.warning("请输入评价内容");
            return;
          }
          
          api.update(this.reviewForm).then(() => {
            this.$message.success("更新成功");
            this.editing = false;
            this.getList();
          }).catch(err => {
            console.error("更新评价失败:", err);
            const errorMsg = err.response?.data?.message || err.message || "更新评价失败，请稍后重试";
            this.$message.error(errorMsg);
          });
        }
      });
    },
    deleteItem(id) {
      this.$confirm("确定要删除此评价吗？", "提示", {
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
    handleCourseChange(value) {
      // 当课程选择改变时，清除验证错误
      if (value && this.$refs.reviewFormRef) {
        this.$refs.reviewFormRef.clearValidate('courseId');
      }
    },
    resetForm() {
      this.reviewForm = {
        id: null,
        courseId: null,
        rating: 5,
        content: ""
      };
      // 清除表单验证状态
      this.$nextTick(() => {
        if (this.$refs.reviewFormRef) {
          this.$refs.reviewFormRef.clearValidate();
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
.review-wrap {
  padding: 20px;
}
</style>

