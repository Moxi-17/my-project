<template>
  <div class="announcement-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-paper" style="font-size: 26px;"> 公告通知</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="query-form">
        <el-row :gutter="20">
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
                :key="course.courseId"
                :label="course.courseName"
                :value="course.courseId"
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
          <el-table-column label="标题" prop="title" width="300" />
          <el-table-column label="类型" width="120">
            <template slot-scope="scope">
              <span v-if="scope.row.type === 1">系统公告</span>
              <span v-else-if="scope.row.type === 2">课程公告</span>
              <span v-else-if="scope.row.type === 3">选课公告</span>
            </template>
          </el-table-column>
          <el-table-column label="发布时间" prop="createTime" width="180" />
          <el-table-column align="center" label="操作" width="200px" fixed="right">
            <template slot-scope="scope">
              <el-button @click="viewDetail(scope.row)" type="primary" size="small">
                查看详情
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

      <!-- 详情对话框 -->
      <el-dialog :visible.sync="detailVisible" title="公告详情" width="70%">
        <div v-if="currentAnnouncement">
          <h2>{{ currentAnnouncement.title }}</h2>
          <div style="margin: 20px 0; color: #666;">
            <span>类型：</span>
            <span v-if="currentAnnouncement.type === 1">系统公告</span>
            <span v-else-if="currentAnnouncement.type === 2">课程公告</span>
            <span v-else-if="currentAnnouncement.type === 3">选课公告</span>
            <span style="margin-left: 20px;">发布时间：{{ currentAnnouncement.createTime }}</span>
          </div>
          <div style="white-space: pre-wrap; line-height: 1.8;">
            {{ currentAnnouncement.content }}
          </div>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/announcement";
import * as courseApi from "../../api/student/course";

export default {
  name: "StudentAnnouncement",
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
      detailVisible: false,
      currentAnnouncement: null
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
          // 计算页数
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
          this.tableData = Array.isArray(res) ? res : [];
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
    viewDetail(row) {
      api.get(row.id).then(res => {
        this.currentAnnouncement = res;
        this.detailVisible = true;
      }).catch(err => {
        console.error("获取公告详情失败:", err);
        this.$message.error("获取公告详情失败，请稍后重试");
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
.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>



