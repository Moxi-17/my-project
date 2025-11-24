import * as ajax from "../common/ajax";

// Homework APIs
export const get = id => ajax.get("/homework/" + id);

export const create = entity => ajax.post("/homework", entity);

export const deleteItem = id => ajax.pureDelete("/homework/" + id);

export const update = entity => ajax.put("/homework", entity);

export const listByCourseId = courseId => ajax.get("/homework/course/" + courseId);

export const listByTeacherId = teacherId => ajax.get("/homework/teacher/" + teacherId);

export const getPageCount = (courseId, teacherId) =>
  ajax.get("/homework/page/count", {
    courseId: courseId,
    teacherId: teacherId
  });

export const getPage = (index, courseId, teacherId) =>
  ajax.get("/homework/page/" + index, {
    courseId: courseId,
    teacherId: teacherId
  });

// HomeworkSubmit APIs
export const getSubmit = id => ajax.get("/homework/submit/" + id);

export const createSubmit = entity => ajax.post("/homework/submit", entity);

export const updateSubmit = entity => ajax.put("/homework/submit", entity);

export const gradeSubmit = entity => ajax.put("/homework/submit/grade", entity);

export const listSubmitByHomeworkId = homeworkId => ajax.get("/homework/submit/homework/" + homeworkId);

export const listSubmitByStudentId = studentId => ajax.get("/homework/submit/student/" + studentId);

export const getSubmitPageCount = (homeworkId, studentId) =>
  ajax.get("/homework/submit/page/count", {
    homeworkId: homeworkId,
    studentId: studentId
  });

export const getSubmitPage = (index, homeworkId, studentId) =>
  ajax.get("/homework/submit/page/" + index, {
    homeworkId: homeworkId,
    studentId: studentId
  });

export const pageSize = 20;





