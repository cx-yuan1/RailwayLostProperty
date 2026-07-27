package com.station.lostfound.service;

import com.station.lostfound.entity.Location;
import java.util.List;

/**
 * 地点服务接口
 */
public interface LocationService {

    Location findById(Long id);

    List<Location> findAllEnabled();

    List<Location> findListWithStats(Integer status);

    boolean add(Location location);

    boolean update(Location location);

    int delete(Long id);
}
