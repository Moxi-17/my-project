import * as ajax from "../common/ajax";

export const get = id => ajax.get("/announcement/" + id);

export const create = entity => ajax.post("/announcement", entity);

export const deleteItem = id => ajax.pureDelete("/announcement/" + id);

export const update = entity => ajax.put("/announcement", entity);

export const list = () => ajax.pureGet("/announcement");

export const listByType = type => ajax.get("/announcement/type/" + type);

export const listByCourseId = courseId => ajax.get("/announcement/course/" + courseId);

export const getPageCount = (type, courseId) =>
  ajax.get("/announcement/page/count", {
    type: type,
    courseId: courseId
  });

export const getPage = (index, type, courseId) =>
  ajax.get("/announcement/page/" + index, {
    type: type,
    courseId: courseId
  });

export const pageSize = 20;





