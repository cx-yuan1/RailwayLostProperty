package com.station.lostfound.mapper;

import com.station.lostfound.entity.LostItem;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 遗失物品数据访问接口
 */
public interface LostItemMapper {

    /**
     * 根据ID查询
     * @param id 物品ID
     * @return 物品信息
     */
    LostItem findById(@Param("id") Long id);

    /**
     * 查询物品列表
     * @param params 查询条件
     * @return 物品列表
     */
    List<LostItem> findList(Map<String, Object> params);

    /**
     * 查询用户的遗失申报
     * @param reporterId 申报人ID
     * @return 物品列表
     */
    List<LostItem> findByReporterId(@Param("reporterId") Long reporterId);

    /**
     * 新增物品
     * @param item 物品信息
     * @return 影响行数
     */
    int insert(LostItem item);

    /**
     * 更新物品
     * @param item 物品信息
     * @return 影响行数
     */
    int update(LostItem item);

    /**
     * 删除物品
     * @param id 物品ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 更新物品状态
     * @param id 物品ID
     * @param status 状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 匹配捡拾物品
     * @param id 遗失物品ID
     * @param foundId 捡拾物品ID
     * @return 影响行数
     */
    int matchFoundItem(@Param("id") Long id, @Param("foundId") Long foundId);

    /**
     * 取消匹配
     * @param id 遗失物品ID
     * @return 影响行数
     */
    int unmatch(@Param("id") Long id);

    /**
     * 统计总数
     * @return 总数
     */
    int countTotal();
}
