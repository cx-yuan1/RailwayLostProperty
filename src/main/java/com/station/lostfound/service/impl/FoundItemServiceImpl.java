package com.station.lostfound.service.impl;

import com.station.lostfound.entity.FoundItem;
import com.station.lostfound.mapper.FoundItemMapper;
import com.station.lostfound.service.FoundItemService;
import com.station.lostfound.util.CodeGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 捡拾物品服务实现类
 */
@Service
public class FoundItemServiceImpl implements FoundItemService {

    @Autowired
    private FoundItemMapper foundItemMapper;

    @Override
    public FoundItem findById(Long id) {
        return foundItemMapper.findById(id);
    }

    @Override
    public List<FoundItem> findList(Map<String, Object> params) {
        return foundItemMapper.findList(params);
    }

    @Override
    public List<FoundItem> findPublicList(Map<String, Object> params) {
        return foundItemMapper.findPublicList(params);
    }

    @Override
    public boolean add(FoundItem item) {
        // 生成物品编码
        item.setItemCode(CodeGenerator.generateItemCode());
        // 默认状态为待存储
        if (item.getStatus() == null) {
            item.setStatus(0);
        }
        return foundItemMapper.insert(item) > 0;
    }

    @Override
    public boolean update(FoundItem item) {
        return foundItemMapper.update(item) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return foundItemMapper.deleteById(id) > 0;
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        return foundItemMapper.updateStatus(id, status) > 0;
    }

    @Override
    public List<Map<String, Object>> countByStatus() {
        return foundItemMapper.countByStatus();
    }

    @Override
    public List<Map<String, Object>> countByCategory() {
        return foundItemMapper.countByCategory();
    }

    @Override
    public int countTotal() {
        return foundItemMapper.countTotal();
    }
}
