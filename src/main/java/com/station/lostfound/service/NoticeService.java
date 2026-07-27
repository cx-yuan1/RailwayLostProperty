package com.station.lostfound.service;

import com.station.lostfound.entity.Notice;
import java.util.List;

/**
 * 公告服务接口
 */
public interface NoticeService {

    /**
     * 根据ID查询
     * @param id 公告ID
     * @return 公告信息
     */
    Notice findById(Long id);

    /**
     * 查询公告列表
     * @param notice 查询条件
     * @return 公告列表
     */
    List<Notice> findList(Notice notice);

    /**
     * 查询已发布的公告
     * @return 公告列表
     */
    List<Notice> findPublished();

    /**
     * 新增公告
     * @param notice 公告信息
     * @return 是否成功
     */
    boolean add(Notice notice);

    /**
     * 更新公告
     * @param notice 公告信息
     * @return 是否成功
     */
    boolean update(Notice notice);

    /**
     * 删除公告
     * @param id 公告ID
     * @return 是否成功
     */
    boolean delete(Long id);

    /**
     * 发布/下架公告
     * @param id 公告ID
     * @param status 状态
     * @return 是否成功
     */
    boolean updateStatus(Long id, Integer status);
}
