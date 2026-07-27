package com.station.lostfound.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 遗失物品实体类
 */
@Data
public class LostItem {
    
    /** 主键 */
    private Long id;
    
    /** 物品类别 */
    private String category;
    
    /** 物品名称 */
    private String itemName;
    
    /** 物品特征描述 */
    private String description;
    
    /** 地点ID */
    private Long locationId;
    
    /** 遗失地点(兼容旧数据) */
    private String lostLocation;
    
    /** 地点名称（非数据库字段） */
    private String locationName;
    
    /** 遗失时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime lostTime;
    
    /** 联系人姓名 */
    private String contactName;
    
    /** 联系电话 */
    private String contactPhone;
    
    /** 状态(0待匹配,1已匹配,2已找回,3已关闭) */
    private Integer status;
    
    /** 申报人ID */
    private Long reporterId;
    
    /** 图片URL */
    private String imageUrl;
    
    /** 匹配的捡拾物品ID */
    private Long matchedFoundId;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 申报人姓名（非数据库字段） */
    private String reporterName;
    
    /** 匹配的捡拾物品信息（非数据库字段） */
    private FoundItem matchedFoundItem;

    /**
     * 获取状态名称
     */
    public String getStatusName() {
        if (status == null) return "";
        switch (status) {
            case 0: return "待匹配";
            case 1: return "已匹配";
            case 2: return "已找回";
            case 3: return "已关闭";
            default: return "未知";
        }
    }
}
