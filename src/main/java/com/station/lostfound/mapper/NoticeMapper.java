package com.station.lostfound.mapper;

import com.station.lostfound.entity.Notice;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 招领公告数据访问接口
 */
public interface NoticeMapper {

    /**
     * 根据ID查询
     * @param id 公告ID
     * @return 公告信息
     */
    Notice findById(@Param("id") Long id);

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
     * @return 影响行数
     */
    int insert(Notice notice);

    /**
     * 更新公告
     * @param notice 公告信息
     * @return 影响行数
     */
    int update(Notice notice);

    /**
     * 删除公告
     * @param id 公告ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 更新公告状态
     * @param id 公告ID
     * @param status 状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
