package com.station.lostfound.mapper;

import com.station.lostfound.entity.ClaimRecord;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 认领记录数据访问接口
 */
public interface ClaimRecordMapper {

    /**
     * 根据ID查询
     * @param id 记录ID
     * @return 认领记录
     */
    ClaimRecord findById(@Param("id") Long id);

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
    List<ClaimRecord> findByClaimerId(@Param("claimerId") Long claimerId);

    /**
     * 查询物品的认领记录
     * @param foundItemId 捡拾物品ID
     * @return 记录列表
     */
    List<ClaimRecord> findByFoundItemId(@Param("foundItemId") Long foundItemId);

    /**
     * 新增认领记录
     * @param record 认领记录
     * @return 影响行数
     */
    int insert(ClaimRecord record);

    /**
     * 更新认领记录
     * @param record 认领记录
     * @return 影响行数
     */
    int update(ClaimRecord record);

    /**
     * 删除认领记录
     * @param id 记录ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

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
     * @return 数量
     */
    int checkExists(@Param("foundItemId") Long foundItemId, @Param("claimerId") Long claimerId);
}
