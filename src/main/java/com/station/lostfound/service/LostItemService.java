package com.station.lostfound.service;

import com.station.lostfound.entity.LostItem;
import java.util.List;
import java.util.Map;

/**
 * 遗失物品服务接口
 */
public interface LostItemService {

    /**
     * 根据ID查询
     * @param id 物品ID
     * @return 物品信息
     */
    LostItem findById(Long id);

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
    List<LostItem> findByReporterId(Long reporterId);

    /**
     * 新增物品
     * @param item 物品信息
     * @return 是否成功
     */
    boolean add(LostItem item);

    /**
     * 更新物品
     * @param item 物品信息
     * @return 是否成功
     */
    boolean update(LostItem item);

    /**
     * 删除物品
     * @param id 物品ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 更新物品状态
     * @param id 物品ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateStatus(Long id, Integer status);

    /**
     * 匹配捡拾物品
     * @param lostId 遗失物品ID
     * @param foundId 捡拾物品ID
     * @return 是否成功
     */
    boolean matchFoundItem(Long lostId, Long foundId);

    /**
     * 取消匹配
     * @param id 遗失物品ID
     * @return 是否成功
     */
    boolean unmatch(Long id);

    /**
     * 统计总数
     * @return 总数
     */
    int countTotal();
}
