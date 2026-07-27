package com.station.lostfound.service;

import com.station.lostfound.entity.ClaimRecord;
import java.util.List;
import java.util.Map;

/**
 * 认领服务接口
 */
public interface ClaimService {

    /**
     * 根据ID查询
     * @param id 记录ID
     * @return 认领记录
     */
    ClaimRecord findById(Long id);

    /**
     * 查询认领记录列表
     * @param params 查询条件
     * @return 记录列表
     */
    List<ClaimRecord> findList(Map<String, Object> params);

    /**
     * 查询用户的认领记录
     * @param claimerId 认领人ID
     * @return 记录列表
     */
    List<ClaimRecord> findByClaimerId(Long claimerId);

    /**
     * 提交认领申请
     * @param record 认领记录
     * @return 是否成功
     */
    boolean apply(ClaimRecord record);

    /**
     * 审核认领申请
     * @param id 记录ID
     * @param status 审核状态（1通过，2拒绝）
     * @param reviewerId 审核人ID
     * @param remark 审核备注
     * @return 是否成功
     */
    boolean review(Long id, Integer status, Long reviewerId, String remark);

    /**
     * 确认领取
     * @param id 记录ID
     * @return 是否成功
     */
    boolean confirmCollect(Long id);

    /**
     * 统计待审核数量
     * @return 数量
     */
    int countPending();

    /**
     * 统计认领成功数量
     * @return 数量
     */
    int countSuccess();

    /**
     * 检查是否已申请认领
     * @param foundItemId 捡拾物品ID
     * @param claimerId 认领人ID
     * @return 是否已申请
     */
    boolean checkExists(Long foundItemId, Long claimerId);
}
