<template>
  <div class="announcement-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-paper" style="font-size: 26px;"> 公告管理</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="query-form">
        <el-row :gutter="20">
          <el-col :span="4">
            <el-button @click="create" type="primary">
              <i class="iconfont icon-r-add" style="font-size: 18px;"> 发布公告</i>
            </el-button>
          </el-col>
          <el-col :span="6">
            <el-select v-model="queryForm.type" placeholder="公告类型" clearable @change="query" style="width: 100%;">
              <el-option label="系统公告" :value="1" />
              <el-option label="课程公告" :value="2" />
              <el-option label="选课公告" :value="3" />
            </el-select>
          </el-col>
          <el-col :span="6">
            <el-select v-model="queryForm.courseId" placeholder="选择课程" clearable @change="query" style="width: 100%;" filterable>
              <el-option
                v-for="course in courses"
                :key="course.id"
                :label="course.name"
                :value="course.id"
              />
            </el-select>
          </el-col>
          <el-col :span="4">
            <el-button @click="query" type="primary">
              <i class="iconfont icon-r-find" style="font-size: 18px;"> 搜索</i>
            </el-button>
          </el-col>
        </el-row>
      </div>

      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="标题" prop="title" width="300" show-overflow-tooltip />
          <el-table-column label="类型" width="120">
            <template slot-scope="scope">
              <span v-if="scope.row.type === 1">系统公告</span>
              <span v-else-if="scope.row.type === 2">课程公告</span>
              <span v-else-if="scope.row.type === 3">选课公告</span>
            </template>
          </el-table-column>
          <el-table-column label="关联课程" prop="courseName" width="200" />
          <el-table-column label="状态" width="100">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.status === 1" type="success">已发布</el-tag>
              <el-tag v-else type="info">已撤销</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="发布时间" prop="createTime" width="180" />
          <el-table-column align="center" label="操作" width="250px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="viewDetail(scope.row)" type="primary" size="small">
                查看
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

      <div class="pagination">
        <el-pagination
          @current-change="handlePageChange"
          :current-page="pageIndex"
          :page-size="pageSize"
          :total="total"
          layout="total, prev, pager, next"
        />
      </div>

      <!-- 创建/编辑对话框 -->
      <el-dialog :visible.sync="editing" :title="entityForm.id ? '编辑公告' : '发布公告'" width="70%">
        <el-form :model="entityForm" label-width="100px" ref="form">
          <el-form-item label="公告类型" prop="type" :rules="[{ required: true, message: '请选择公告类型' }]">
            <el-select v-model="entityForm.type" placeholder="请选择公告类型" @change="handleTypeChange">
              <el-option label="系统公告" :value="1" />
              <el-option label="课程公告" :value="2" />
              <el-option label="选课公告" :value="3" />
            </el-select>
          </el-form-item>
          <el-form-item 
            label="关联课程" 
            prop="courseId" 
            :rules="entityForm.type === 2 ? [{ required: true, message: '课程公告必须选择课程' }] : []"
            v-if="entityForm.type === 2"
          >
            <el-select v-model="entityForm.courseId" placeholder="请选择课程" filterable style="width: 100%;">
              <el-option
                v-for="course in courses"
                :key="course.id"
                :label="course.name"
                :value="course.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="公告标题" prop="title" :rules="[{ required: true, message: '请输入公告标题' }]">
            <el-input v-model="entityForm.title" placeholder="请输入公告标题" maxlength="100" show-word-limit />
          </el-form-item>
          <el-form-item label="公告内容" prop="content" :rules="[{ required: true, message: '请输入公告内容' }]">
            <el-input
              v-model="entityForm.content"
              type="textarea"
              :rows="10"
              placeholder="请输入公告内容"
            />
          </el-form-item>
          <el-form-item label="状态">
            <el-radio-group v-model="entityForm.status">
              <el-radio :label="1">发布</el-radio>
              <el-radio :label="2">撤销</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-form>
        <span class="dialog-footer" slot="footer">
          <el-button @click="editing = false">取 消</el-button>
          <el-button @click="save" type="primary">确 定</el-button>
        </span>
      </el-dialog>

      <!-- 详情对话框 -->
      <el-dialog :visible.sync="detailVisible" title="公告详情" width="70%">
        <div v-if="currentAnnouncement">
          <h2>{{ currentAnnouncement.title }}</h2>
          <div style="margin: 20px 0; color: #666;">
            <span>类型：</span>
            <span v-if="currentAnnouncement.type === 1">系统公告</span>
            <span v-else-if="currentAnnouncement.type === 2">课程公告</span>
            <span v-else-if="currentAnnouncement.type === 3">选课公告</span>
            <span style="margin-left: 20px;" v-if="currentAnnouncement.courseName">
              关联课程：{{ currentAnnouncement.courseName }}
            </span>
            <span style="margin-left: 20px;">发布时间：{{ currentAnnouncement.createTime }}</span>
          </div>
          <div style="white-space: pre-wrap; line-height: 1.8; padding: 20px; background: #f5f5f5; border-radius: 4px;">
            {{ currentAnnouncement.content }}
          </div>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/announcement";
import * as courseApi from "../../api/teacher/course";

export default {
  name: "TeacherAnnouncement",
  data() {
    return {
      queryForm: {
        type: null,
        courseId: null
      },
      courses: [],
      tableData: [],
      pageSize: api.pageSize,
      pageCount: 1,
      pageIndex: 1,
      total: 0,
      editing: false,
      detailVisible: false,
      currentAnnouncement: null,
      entityForm: {
        id: null,
        type: 1,
        courseId: null,
        title: "",
        content: "",
        status: 1
      }
    };
  },
  methods: {
    getCourses() {
      courseApi.list().then(courses => {
        this.courses = Array.isArray(courses) ? courses : [];
      }).catch(err => {
        console.error("获取课程列表失败:", err);
        this.courses = [];
      });
    },
    query() {
      // 获取总数
      api
        .getPageCount(this.queryForm.type, this.queryForm.courseId)
        .then(res => {
          this.total = res || 0;
          this.pageCount = Math.ceil(this.total / this.pageSize) || 1;
          this.pageIndex = 1;
          this.getPage(1);
        })
        .catch(err => {
          console.error("获取公告总数失败:", err);
          this.total = 0;
          this.pageCount = 1;
          this.getPage(1);
        });
    },
    getPage(pageIndex) {
      api
        .getPage(pageIndex, this.queryForm.type, this.queryForm.courseId)
        .then(res => {
          const announcementList = Array.isArray(res) ? res : [];
          // 为每个公告添加课程名称
          announcementList.forEach(announcement => {
            if (announcement.courseId) {
              const course = this.courses.find(c => c.id === announcement.courseId);
              announcement.courseName = course ? course.name : "";
            }
          });
          this.tableData = announcementList;
        })
        .catch(err => {
          console.error("获取公告列表失败:", err);
          this.tableData = [];
          this.$message.error("获取公告列表失败，请稍后重试");
        });
    },
    handlePageChange(page) {
      this.pageIndex = page;
      this.getPage(page);
    },
    create() {
      this.entityForm = {
        id: null,
        type: 1,
        courseId: null,
        title: "",
        content: "",
        status: 1
      };
      this.editing = true;
      this.$nextTick(() => {
        if (this.$refs.form) {
          this.$refs.form.clearValidate();
        }
      });
    },
    edit(row) {
      this.entityForm = {
        id: row.id,
        type: row.type,
        courseId: row.courseId,
        title: row.title,
        content: row.content,
        status: row.status
      };
      this.editing = true;
      this.$nextTick(() => {
        if (this.$refs.form) {
          this.$refs.form.clearValidate();
        }
      });
    },
    handleTypeChange(value) {
      // 当类型改变时，如果不是课程公告，清空课程选择
      if (value !== 2) {
        this.entityForm.courseId = null;
      }
    },
    save() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const formData = {
            ...this.entityForm
          };
          // 如果不是课程公告，不发送courseId
          if (formData.type !== 2) {
            formData.courseId = null;
          }
          
          if (this.entityForm.id) {
            api.update(formData).then(() => {
              this.$message.success("更新成功");
              this.editing = false;
              this.query();
            }).catch(err => {
              console.error("更新公告失败:", err);
              const errorMsg = err.response?.data?.message || err.message || "更新失败，请稍后重试";
              this.$message.error(errorMsg);
            });
          } else {
            api.create(formData).then(() => {
              this.$message.success("发布成功");
              this.editing = false;
              this.query();
            }).catch(err => {
              console.error("发布公告失败:", err);
              const errorMsg = err.response?.data?.message || err.message || "发布失败，请稍后重试";
              this.$message.error(errorMsg);
            });
          }
        }
      });
    },
    viewDetail(row) {
      api.get(row.id).then(res => {
        // 添加课程名称
        if (res.courseId) {
          const course = this.courses.find(c => c.id === res.courseId);
          res.courseName = course ? course.name : "";
        }
        this.currentAnnouncement = res;
        this.detailVisible = true;
      }).catch(err => {
        console.error("获取公告详情失败:", err);
        this.$message.error("获取公告详情失败，请稍后重试");
      });
    },
    deleteItem(id) {
      this.$confirm("确定要删除此公告吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        api.deleteItem(id).then(() => {
          this.$message.success("删除成功");
          this.query();
        }).catch(err => {
          console.error("删除公告失败:", err);
          const errorMsg = err.response?.data?.message || err.message || "删除失败，请稍后重试";
          this.$message.error(errorMsg);
        });
      });
    }
  },
  created() {
    this.getCourses();
    this.query();
  }
};
</script>

<style scoped>
.announcement-wrap {
  padding: 20px;
}

.query-form {
  margin-bottom: 20px;
}

.table {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

/* 确保选择框和日期选择器宽度一致 */
.el-select,
.el-date-editor {
  width: 100%;
}
</style>

