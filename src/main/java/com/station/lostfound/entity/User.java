package com.station.lostfound.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户实体类
 */
@Data
public class User {
    
    /** 主键 */
    private Long id;
    
    /** 用户名 */
    private String username;
    
    /** 密码(加密) */
    private String password;
    
    /** 真实姓名 */
    private String realName;
    
    /** 联系电话 */
    private String phone;
    
    /** 头像图片 */
    private String avatar;
    
    /** 角色(1管理员,2工作人员,3旅客) */
    private Integer role;
    
    /** 状态(0禁用,1启用) */
    private Integer status;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 更新时间 */
    private LocalDateTime updateTime;

    /**
     * 获取角色名称
     */
    public String getRoleName() {
        if (role == null) return "";
        switch (role) {
            case 1: return "管理员";
            case 2: return "工作人员";
            case 3: return "旅客";
            default: return "未知";
        }
    }

    /**
     * 获取状态名称
     */
    public String getStatusName() {
        if (status == null) return "";
        return status == 1 ? "启用" : "禁用";
    }
}
