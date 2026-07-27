package com.station.lostfound.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 捡拾物品实体类
 */
@Data
public class FoundItem {
    
    /** 主键 */
    private Long id;
    
    /** 物品编码 */
    private String itemCode;
    
    /** 物品类别 */
    private String category;
    
    /** 物品名称 */
    private String itemName;
    
    /** 物品特征描述 */
    private String description;
    
    /** 地点ID */
    private Long locationId;
    
    /** 拾获地点(兼容旧数据) */
    private String foundLocation;
    
    /** 地点名称（非数据库字段） */
    private String locationName;
    
    /** 拾获时间 */
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime foundTime;
    
    /** 存储位置 */
    private String storageLocation;
    
    /** 物品图片 */
    private String imageUrl;
    
    /** 状态(0待存储,1已存储,2已认领,3已过期) */
    private Integer status;
    
    /** 登记人ID */
    private Long finderId;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 登记人姓名（非数据库字段） */
    private String finderName;

    /**
     * 获取状态名称
     */
    public String getStatusName() {
        if (status == null) return "";
        switch (status) {
            case 0: return "待存储";
            case 1: return "已存储";
            case 2: return "已认领";
            case 3: return "已过期";
            default: return "未知";
        }
    }
}
