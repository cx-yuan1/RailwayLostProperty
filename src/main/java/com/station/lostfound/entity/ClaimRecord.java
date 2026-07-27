package com.station.lostfound.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 认领记录实体类
 */
@Data
public class ClaimRecord {
    
    /** 主键 */
    private Long id;
    
    /** 捡拾物品ID */
    private Long foundItemId;
    
    /** 遗失物品ID(可空) */
    private Long lostItemId;
    
    /** 认领人ID */
    private Long claimerId;
    
    /** 认领说明 */
    private String claimReason;
    
    /** 凭证图片 */
    private String imageUrl;
    
    /** 状态(0待审核,1审核通过,2审核拒绝,3已领取) */
    private Integer status;
    
    /** 审核人ID */
    private Long reviewerId;
    
    /** 审核时间 */
    private LocalDateTime reviewTime;
    
    /** 审核备注 */
    private String reviewRemark;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;

    /** 关联信息（非数据库字段） */
    private String claimerName;
    private String reviewerName;
    private FoundItem foundItem;

    /**
     * 获取状态名称
     */
    public String getStatusName() {
        if (status == null) return "";
        switch (status) {
            case 0: return "待审核";
            case 1: return "审核通过";
            case 2: return "审核拒绝";
            case 3: return "已领取";
            default: return "未知";
        }
    }
}
