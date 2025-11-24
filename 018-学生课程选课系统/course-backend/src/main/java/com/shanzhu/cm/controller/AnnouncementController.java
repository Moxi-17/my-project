package com.shanzhu.cm.controller;

import com.shanzhu.cm.service.AnnouncementService;
import com.shanzhu.cm.model.entity.AnnouncementEntity;
import com.shanzhu.cm.model.vo.response.ResultVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 公告 控制层
 *
 * @author: ShanZhu
 * @date: 2024-07-24
 */
@RequestMapping("/announcement")
@RestController
public class AnnouncementController extends BaseController {
    private final AnnouncementService service;

    public AnnouncementController(AnnouncementService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResultVO get(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    public ResultVO create(@RequestBody @Validated AnnouncementEntity entity) {
        return service.create(entity);
    }

    @DeleteMapping("/{id}")
    public ResultVO delete(@PathVariable Integer id) {
        return service.delete(id);
    }

    @PutMapping
    public ResultVO update(@RequestBody @Validated AnnouncementEntity entity) {
        return service.update(entity);
    }

    @GetMapping
    public ResultVO list() {
        return service.list();
    }

    @GetMapping("/type/{type}")
    public ResultVO listByType(@PathVariable Integer type) {
        return service.listByType(type);
    }

    @GetMapping("/course/{courseId}")
    public ResultVO listByCourseId(@PathVariable Integer courseId) {
        return service.listByCourseId(courseId);
    }

    @RequestMapping("/page/count")
    public ResultVO getPageCount(Integer type, Integer courseId) {
        return service.getPageCount(type, courseId);
    }

    @RequestMapping("/page")
    public ResultVO getPage(Integer type, Integer courseId) {
        return service.getPage(1, type, courseId);
    }

    @RequestMapping("/page/{index}")
    public ResultVO getPage(@PathVariable Integer index, Integer type, Integer courseId) {
        return service.getPage(index, type, courseId);
    }
}





