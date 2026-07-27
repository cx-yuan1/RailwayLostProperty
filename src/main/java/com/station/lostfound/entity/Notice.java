package com.station.lostfound.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 招领公告实体类
 */
@Data
public class Notice {
    
    /** 主键 */
    private Long id;
    
    /** 公告标题 */
    private String title;
    
    /** 公告内容 */
    private String content;
    
    /** 发布人ID */
    private Long publisherId;
    
    /** 状态(0下架,1发布) */
    private Integer status;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 发布人姓名（非数据库字段） */
    private String publisherName;

    /**
     * 获取状态名称
     */
    public String getStatusName() {
        if (status == null) return "";
        return status == 1 ? "已发布" : "已下架";
    }
}
