package com.station.lostfound.service.impl;

import com.station.lostfound.entity.Location;
import com.station.lostfound.mapper.LocationMapper;
import com.station.lostfound.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地点服务实现类
 */
@Service
public class LocationServiceImpl implements LocationService {

    @Autowired
    private LocationMapper locationMapper;

    @Override
    public Location findById(Long id) {
        return locationMapper.findById(id);
    }

    @Override
    public List<Location> findAllEnabled() {
        return locationMapper.findAllEnabled();
    }

    @Override
    public List<Location> findListWithStats(Integer status) {
        return locationMapper.findListWithStats(status);
    }

    @Override
    public boolean add(Location location) {
        if (location.getSortOrder() == null) {
            location.setSortOrder(0);
        }
        if (location.getStatus() == null) {
            location.setStatus(1);
        }
        return locationMapper.insert(location) > 0;
    }

    @Override
    public boolean update(Location location) {
        return locationMapper.update(location) > 0;
    }

    @Override
    public int delete(Long id) {
        int usage = locationMapper.countUsage(id);
        if (usage > 0) {
            return usage;
        }
        locationMapper.deleteById(id);
        return 0;
    }
}
