package com.station.lostfound.mapper;

import com.station.lostfound.entity.Location;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地点数据访问接口
 */
@Mapper
public interface LocationMapper {

    Location findById(Long id);

    List<Location> findAllEnabled();

    List<Location> findListWithStats(@Param("status") Integer status);

    int insert(Location location);

    int update(Location location);

    int deleteById(Long id);

    int countUsage(Long id);
}
