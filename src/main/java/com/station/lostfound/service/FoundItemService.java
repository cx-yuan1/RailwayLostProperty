package com.station.lostfound.service;

import com.station.lostfound.entity.FoundItem;
import java.util.List;
import java.util.Map;

/**
 * 捡拾物品服务接口
 */
public interface FoundItemService {

    /**
     * 根据ID查询
     * @param id 物品ID
     * @return 物品信息
     */
    FoundItem findById(Long id);

    /**
     * 查询物品列表
     * @param params 查询条件
     * @return 物品列表
     */
    List<FoundItem> findList(Map<String, Object> params);

    /**
     * 查询可认领物品列表（公开展示）
     * @param params 查询条件
     * @return 物品列表
     */
    List<FoundItem> findPublicList(Map<String, Object> params);

    /**
     * 新增物品
     * @param item 物品信息
     * @return 是否成功
     */
    boolean add(FoundItem item);

    /**
     * 更新物品
     * @param item 物品信息
     * @return 是否成功
     */
    boolean update(FoundItem item);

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
     * 统计各状态数量
     * @return 统计结果
     */
    List<Map<String, Object>> countByStatus();

    /**
     * 统计各类别数量
     * @return 统计结果
     */
    List<Map<String, Object>> countByCategory();

    /**
     * 统计总数
     * @return 总数
     */
    int countTotal();
}
