package com.station.lostfound.service.impl;

import com.station.lostfound.entity.Notice;
import com.station.lostfound.mapper.NoticeMapper;
import com.station.lostfound.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告服务实现类
 */
@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public Notice findById(Long id) {
        return noticeMapper.findById(id);
    }

    @Override
    public List<Notice> findList(Notice notice) {
        return noticeMapper.findList(notice);
    }

    @Override
    public List<Notice> findPublished() {
        return noticeMapper.findPublished();
    }

    @Override
    public boolean add(Notice notice) {
        if (notice.getStatus() == null) {
            notice.setStatus(1);
        }
        return noticeMapper.insert(notice) > 0;
    }

    @Override
    public boolean update(Notice notice) {
        return noticeMapper.update(notice) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return noticeMapper.deleteById(id) > 0;
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        return noticeMapper.updateStatus(id, status) > 0;
    }
}
