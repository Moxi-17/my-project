import * as ajax from "../common/ajax";

export const get = id => ajax.get("/course-review/" + id);

export const create = entity => ajax.post("/course-review", entity);

export const deleteItem = id => ajax.pureDelete("/course-review/" + id);

export const update = entity => ajax.put("/course-review", entity);

export const listByCourseId = courseId => ajax.get("/course-review/course/" + courseId);

export const listByStudentId = studentId => ajax.get("/course-review/student/" + studentId);

export const getPageCount = (courseId, studentId) =>
  ajax.get("/course-review/page/count", {
    courseId: courseId,
    studentId: studentId
  });

export const getPage = (index, courseId, studentId) =>
  ajax.get("/course-review/page/" + index, {
    courseId: courseId,
    studentId: studentId
  });

export const pageSize = 20;





