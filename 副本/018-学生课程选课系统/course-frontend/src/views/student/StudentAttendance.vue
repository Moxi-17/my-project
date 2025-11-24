<template>
  <div class="attendance-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-find" style="font-size: 26px;"> 我的考勤</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="query-form">
        <el-row :gutter="20">
          <el-col :span="4">
            <el-select v-model="queryForm.courseId" placeholder="选择课程" clearable @change="query" style="width: 100%;">
              <el-option
                v-for="course in courses"
                :key="course.courseId"
                :label="course.courseName"
                :value="course.courseId"
              />
            </el-select>
          </el-col>
          <el-col :span="4">
            <el-date-picker
              v-model="queryForm.date"
              type="date"
              placeholder="选择日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              @change="query"
              style="width: 100%;"
            />
          </el-col>
          <el-col :span="3">
            <el-button @click="query" type="primary">
              <i class="iconfont icon-r-find" style="font-size: 18px;"> 搜索</i>
            </el-button>
          </el-col>
        </el-row>
      </div>

      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="课程名" prop="courseName" width="200" />
          <el-table-column label="日期" prop="date" width="120" />
          <el-table-column label="时段" width="120">
            <template slot-scope="scope">
              <span v-if="scope.row.time === 1">第1-2节</span>
              <span v-else-if="scope.row.time === 2">第3-4节</span>
              <span v-else-if="scope.row.time === 3">第5-6节</span>
              <span v-else-if="scope.row.time === 4">第7-8节</span>
            </template>
          </el-table-column>
          <el-table-column label="考勤状态" width="120">
            <template slot-scope="scope">
              <el-tag v-if="scope.row.status === 1" type="success">正常</el-tag>
              <el-tag v-else-if="scope.row.status === 2" type="warning">迟到</el-tag>
              <el-tag v-else-if="scope.row.status === 3" type="warning">早退</el-tag>
              <el-tag v-else-if="scope.row.status === 4" type="danger">缺席</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="备注" prop="remark" show-overflow-tooltip />
          <el-table-column label="记录时间" prop="createTime" width="180" />
        </el-table>
      </div>

      <div class="pagination">
        <el-pagination
          @current-change="handlePageChange"
          :current-page="pageIndex"
          :page-size="pageSize"
          :total="pageCount * pageSize"
          layout="total, prev, pager, next"
        />
      </div>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/attendance";
import * as courseApi from "../../api/student/course";

export default {
  name: "StudentAttendance",
  data() {
    return {
      queryForm: {
        courseId: null,
        date: null
      },
      courses: [],
      tableData: [],
      pageSize: api.pageSize,
      pageCount: 1,
      pageIndex: 1
    };
  },
  methods: {
    getCourses() {
      courseApi.list().then(res => {
        this.courses = res;
      });
    },
    query() {
      const studentId = this.$store.state.status.userId;
      const date = this.queryForm.date ? new Date(this.queryForm.date) : null;
      api
        .getPageCount(this.queryForm.courseId, studentId, date)
        .then(res => {
          this.pageCount = res || 1;
          this.pageIndex = 1;
          this.getPage(1);
        })
        .catch(err => {
          console.error("获取考勤记录数量失败:", err);
          this.$message.error("获取考勤记录失败");
          this.pageCount = 1;
          this.tableData = [];
        });
    },
    getPage(pageIndex) {
      const studentId = this.$store.state.status.userId;
      const date = this.queryForm.date ? new Date(this.queryForm.date) : null;
      api
        .getPage(pageIndex, this.queryForm.courseId, studentId, date)
        .then(res => {
          // 确保返回的是数组
          const records = Array.isArray(res) ? res : [];
          // 添加课程名称
          records.forEach(record => {
            const course = this.courses.find(c => c.courseId === record.courseId);
            record.courseName = course ? course.courseName : "";
            // 格式化日期显示
            if (record.date && typeof record.date === 'string' && record.date.includes('T')) {
              record.date = record.date.split('T')[0];
            }
          });
          this.tableData = records;
        })
        .catch(err => {
          console.error("获取考勤记录失败:", err);
          this.$message.error("获取考勤记录失败，请稍后重试");
          this.tableData = [];
        });
    },
    handlePageChange(page) {
      this.pageIndex = page;
      this.getPage(page);
    }
  },
  created() {
    this.getCourses();
    this.query();
  }
};
</script>

<style scoped>
.attendance-wrap {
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

