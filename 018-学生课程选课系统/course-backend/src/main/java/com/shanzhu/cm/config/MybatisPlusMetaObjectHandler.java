package com.shanzhu.cm.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * MyBatis-Plus 自动填充处理器
 * 用于自动填充 createTime 和 updateTime 字段
 */
@Component
public class MybatisPlusMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        Date now = new Date();
        // 自动填充 createTime
        this.strictInsertFill(metaObject, "createTime", Date.class, now);
        // 自动填充 updateTime
        this.strictInsertFill(metaObject, "updateTime", Date.class, now);
        // 自动填充 submitTime (用于 HomeworkSubmitEntity)
        this.strictInsertFill(metaObject, "submitTime", Date.class, now);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        Date now = new Date();
        // 自动填充 updateTime
        this.strictUpdateFill(metaObject, "updateTime", Date.class, now);
    }
}





