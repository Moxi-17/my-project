import * as ajax from "../../common/ajax";

export const list = () => ajax.pureGet("/teacher/course/list");

export const getCourseStudents = courseId => ajax.get("/teacher/course/" + courseId + "/students");
