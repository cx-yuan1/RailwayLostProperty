package com.station.lostfound.common;

/**
 * 系统常量定义
 */
public class Constants {

    private Constants() {}

    /** Session中存储用户信息的Key */
    public static final String SESSION_USER = "loginUser";

    /**
     * 用户角色
     */
    public static class Role {
        /** 管理员 */
        public static final int ADMIN = 1;
        /** 工作人员 */
        public static final int STAFF = 2;
        /** 旅客 */
        public static final int PASSENGER = 3;
    }

    /**
     * 用户状态
     */
    public static class UserStatus {
        /** 禁用 */
        public static final int DISABLED = 0;
        /** 启用 */
        public static final int ENABLED = 1;
    }

    /**
     * 捡拾物品状态
     */
    public static class FoundItemStatus {
        /** 待存储 */
        public static final int PENDING = 0;
        /** 已存储 */
        public static final int STORED = 1;
        /** 已认领 */
        public static final int CLAIMED = 2;
        /** 已过期 */
        public static final int EXPIRED = 3;
    }

    /**
     * 遗失物品状态
     */
    public static class LostItemStatus {
        /** 待匹配 */
        public static final int PENDING = 0;
        /** 已匹配 */
        public static final int MATCHED = 1;
        /** 已找回 */
        public static final int FOUND = 2;
        /** 已关闭 */
        public static final int CLOSED = 3;
    }

    /**
     * 认领状态
     */
    public static class ClaimStatus {
        /** 待审核 */
        public static final int PENDING = 0;
        /** 审核通过 */
        public static final int APPROVED = 1;
        /** 审核拒绝 */
        public static final int REJECTED = 2;
        /** 已领取 */
        public static final int COLLECTED = 3;
    }

    /**
     * 物品类别
     */
    public static class ItemCategory {
        public static final String ELECTRONICS = "电子产品";
        public static final String DOCUMENTS = "证件";
        public static final String BAGS = "箱包";
        public static final String CLOTHING = "衣物";
        public static final String VALUABLES = "贵重物品";
        public static final String OTHERS = "其他";
    }
}
