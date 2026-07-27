package com.station.lostfound.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 地点实体类
 */
@Data
public class Location {
    
    /** 主键 */
    private Long id;
    
    /** 地点名称 */
    private String name;
    
    /** 排序号 */
    private Integer sortOrder;
    
    /** 状态(0禁用/1启用) */
    private Integer status;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;
    
    /** 统计字段（非数据库字段） */
    private Integer foundCount;
    private Integer lostCount;
}
