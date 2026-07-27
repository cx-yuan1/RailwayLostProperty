package com.station.lostfound.service.impl;

import com.station.lostfound.entity.LostItem;
import com.station.lostfound.mapper.LostItemMapper;
import com.station.lostfound.service.LostItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 遗失物品服务实现类
 */
@Service
public class LostItemServiceImpl implements LostItemService {

    @Autowired
    private LostItemMapper lostItemMapper;

    @Override
    public LostItem findById(Long id) {
        return lostItemMapper.findById(id);
    }

    @Override
    public List<LostItem> findList(Map<String, Object> params) {
        return lostItemMapper.findList(params);
    }

    @Override
    public List<LostItem> findByReporterId(Long reporterId) {
        return lostItemMapper.findByReporterId(reporterId);
    }

    @Override
    public boolean add(LostItem item) {
        // 默认状态为待匹配
        if (item.getStatus() == null) {
            item.setStatus(0);
        }
        return lostItemMapper.insert(item) > 0;
    }

    @Override
    public boolean update(LostItem item) {
        return lostItemMapper.update(item) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return lostItemMapper.deleteById(id) > 0;
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        return lostItemMapper.updateStatus(id, status) > 0;
    }

    @Override
    public boolean matchFoundItem(Long lostId, Long foundId) {
        return lostItemMapper.matchFoundItem(lostId, foundId) > 0;
    }

    @Override
    public boolean unmatch(Long id) {
        return lostItemMapper.unmatch(id) > 0;
    }

    @Override
    public int countTotal() {
        return lostItemMapper.countTotal();
    }
}
