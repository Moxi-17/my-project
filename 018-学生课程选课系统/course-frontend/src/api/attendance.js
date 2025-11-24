import * as ajax from "../common/ajax";

export const get = id => ajax.get("/attendance/" + id);

export const create = entity => ajax.post("/attendance", entity);

export const deleteItem = id => ajax.pureDelete("/attendance/" + id);

export const update = entity => ajax.put("/attendance", entity);

export const listByCourseId = courseId => ajax.get("/attendance/course/" + courseId);

export const listByStudentId = studentId => ajax.get("/attendance/student/" + studentId);

export const listByCourseAndDate = (courseId, date) => {
  const params = {};
  if (date) {
    params.date = typeof date === 'string' ? date : date.toISOString().split('T')[0];
  }
  return ajax.get("/attendance/course/" + courseId + "/date", params);
};

export const getPageCount = (courseId, studentId, date) => {
  const params = {};
  if (courseId) params.courseId = courseId;
  if (studentId) params.studentId = studentId;
  if (date) params.date = typeof date === 'string' ? date : date.toISOString().split('T')[0];
  return ajax.get("/attendance/page/count", params);
};

export const getPage = (index, courseId, studentId, date) => {
  const params = {};
  if (courseId) params.courseId = courseId;
  if (studentId) params.studentId = studentId;
  if (date) params.date = typeof date === 'string' ? date : date.toISOString().split('T')[0];
  return ajax.get("/attendance/page/" + index, params);
};

export const pageSize = 20;

