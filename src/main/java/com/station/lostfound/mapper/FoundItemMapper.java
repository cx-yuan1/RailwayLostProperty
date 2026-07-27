package com.station.lostfound.mapper;

import com.station.lostfound.entity.FoundItem;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 捡拾物品数据访问接口
 */
public interface FoundItemMapper {

    /**
     * 根据ID查询
     * @param id 物品ID
     * @return 物品信息
     */
    FoundItem findById(@Param("id") Long id);

    /**
     * 根据物品编码查询
     * @param itemCode 物品编码
     * @return 物品信息
     */
    FoundItem findByItemCode(@Param("itemCode") String itemCode);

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
     * @return 影响行数
     */
    int insert(FoundItem item);

    /**
     * 更新物品
     * @param item 物品信息
     * @return 影响行数
     */
    int update(FoundItem item);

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
