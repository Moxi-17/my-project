<template>
  <div class="attendance-wrap">
    <div class="crumbs">
      <el-breadcrumb separator="/">
        <el-breadcrumb-item>
          <i class="iconfont icon-r-find" style="font-size: 26px;"> 考勤管理</i>
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <div class="container">
      <div class="query-form">
        <el-row :gutter="20">
          <el-col :span="4">
            <el-button @click="create" type="primary">
              <i class="iconfont icon-r-add" style="font-size: 18px;"> 添加考勤</i>
            </el-button>
          </el-col>
          <el-col :span="6">
            <el-select v-model="queryForm.courseId" placeholder="选择课程" clearable @change="query" style="width: 100%;">
              <el-option
                v-for="course in courses"
                :key="course.id"
                :label="course.name"
                :value="course.id"
              />
            </el-select>
          </el-col>
          <el-col :span="6">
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
          <el-col :span="4">
            <el-button @click="query" type="primary">
              <i class="iconfont icon-r-find" style="font-size: 18px;"> 搜索</i>
            </el-button>
          </el-col>
        </el-row>
      </div>

      <div class="table">
        <el-table :data="tableData" stripe>
          <el-table-column label="课程名" prop="courseName" width="200" />
          <el-table-column label="学生姓名" prop="studentName" width="150" />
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

      <div class="pagination">
        <el-pagination
          @current-change="handlePageChange"
          :current-page="pageIndex"
          :page-size="pageSize"
          :total="pageCount * pageSize"
          layout="total, prev, pager, next"
        />
      </div>

      <!-- 创建/编辑对话框 -->
      <el-dialog :visible.sync="editing" :title="entityForm.id ? '编辑考勤' : '添加考勤'" width="50%">
        <el-form :model="entityForm" label-width="100px" ref="form">
          <el-form-item label="课程" prop="courseId" :rules="[{ required: true, message: '请选择课程' }]">
            <el-select v-model="entityForm.courseId" placeholder="请选择课程" filterable @change="loadStudentsByCourse">
              <el-option
                v-for="course in courses"
                :key="course.id"
                :label="course.name"
                :value="course.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="学生" prop="studentId" :rules="[{ required: true, message: '请选择学生' }]">
            <el-select v-model="entityForm.studentId" placeholder="请先选择课程" filterable :disabled="!entityForm.courseId">
              <el-option
                v-for="student in students"
                :key="student.studentId"
                :label="student.studentName + '(' + student.studentNumber + ')'"
                :value="student.studentId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="日期" prop="date" :rules="[{ required: true, message: '请选择日期' }]">
            <el-date-picker
              v-model="entityForm.date"
              type="date"
              placeholder="选择日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
            />
          </el-form-item>
          <el-form-item label="时段" prop="time" :rules="[{ required: true, message: '请选择时段' }]">
            <el-select v-model="entityForm.time" placeholder="请选择时段">
              <el-option label="第1-2节" :value="1" />
              <el-option label="第3-4节" :value="2" />
              <el-option label="第5-6节" :value="3" />
              <el-option label="第7-8节" :value="4" />
            </el-select>
          </el-form-item>
          <el-form-item label="考勤状态" prop="status" :rules="[{ required: true, message: '请选择考勤状态' }]">
            <el-select v-model="entityForm.status" placeholder="请选择考勤状态">
              <el-option label="正常" :value="1" />
              <el-option label="迟到" :value="2" />
              <el-option label="早退" :value="3" />
              <el-option label="缺席" :value="4" />
            </el-select>
          </el-form-item>
          <el-form-item label="备注">
            <el-input
              v-model="entityForm.remark"
              type="textarea"
              :rows="3"
              placeholder="请输入备注"
            />
          </el-form-item>
        </el-form>
        <span class="dialog-footer" slot="footer">
          <el-button @click="editing = false">取 消</el-button>
          <el-button @click="save" type="primary">确 定</el-button>
        </span>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import * as api from "../../api/attendance";
import * as courseApi from "../../api/teacher/course";

export default {
  name: "TeacherAttendance",
  data() {
    return {
      queryForm: {
        courseId: null,
        date: null
      },
      courses: [],
      students: [],
      tableData: [],
      pageSize: api.pageSize,
      pageCount: 1,
      pageIndex: 1,
      editing: false,
      entityForm: {}
    };
  },
  methods: {
    getCourses() {
      courseApi.list().then(res => {
        this.courses = res;
        // 如果有选中课程，获取该课程的学生列表
        if (this.queryForm.courseId) {
          this.loadStudentsByCourse(this.queryForm.courseId);
        }
      });
    },
    loadStudentsByCourse(courseId) {
      if (!courseId) {
        this.students = [];
        return;
      }
      courseApi.getCourseStudents(courseId).then(res => {
        this.students = res;
      }).catch(() => {
        this.students = [];
      });
    },
    query() {
      const date = this.queryForm.date ? new Date(this.queryForm.date) : null;
      api
        .getPageCount(this.queryForm.courseId, null, date)
        .then(res => {
          this.pageCount = res;
          this.pageIndex = 1;
          this.getPage(1);
        });
    },
    getPage(pageIndex) {
      const date = this.queryForm.date ? new Date(this.queryForm.date) : null;
      api
        .getPage(pageIndex, this.queryForm.courseId, null, date)
        .then(res => {
          // 添加课程名称和学生名称
          // 获取所有课程的学生列表，用于匹配学生姓名
          const courseIds = [...new Set(res.map(r => r.courseId))];
          const studentMap = {};
          Promise.all(courseIds.map(cId => 
            courseApi.getCourseStudents(cId).then(students => {
              students.forEach(s => {
                studentMap[s.studentId] = s.studentName;
              });
            }).catch(() => {})
          )).then(() => {
            res.forEach(record => {
              const course = this.courses.find(c => c.id === record.courseId);
              record.courseName = course ? course.name : "";
              record.studentName = studentMap[record.studentId] || ("学生" + record.studentId);
            });
            this.tableData = res;
          });
        });
    },
    handlePageChange(page) {
      this.pageIndex = page;
      this.getPage(page);
    },
    create() {
      this.entityForm = {
        id: null,
        courseId: null,
        studentId: null,
        date: "",
        time: null,
        status: 1,
        remark: ""
      };
      this.editing = true;
    },
    edit(row) {
      this.entityForm = { ...row };
      // 转换日期格式
      if (this.entityForm.date) {
        if (typeof this.entityForm.date === 'string' && this.entityForm.date.includes('T')) {
          this.entityForm.date = this.entityForm.date.split('T')[0];
        }
      }
      this.editing = true;
    },
    save() {
      this.$refs.form.validate(valid => {
        if (valid) {
          // 转换日期格式为Date对象
          const formData = {
            ...this.entityForm,
            date: new Date(this.entityForm.date)
          };
          if (this.entityForm.id) {
            api.update(formData).then(() => {
              this.$message.success("更新成功");
              this.editing = false;
              this.getPage(this.pageIndex);
            });
          } else {
            api.create(formData).then(() => {
              this.$message.success("添加成功");
              this.editing = false;
              this.query();
            });
          }
        }
      });
    },
    deleteItem(id) {
      this.$confirm("确定要删除此考勤记录吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        api.deleteItem(id).then(() => {
          this.$message.success("删除成功");
          this.getPage(this.pageIndex);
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

