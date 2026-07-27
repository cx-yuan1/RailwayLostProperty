package com.station.lostfound.service.impl;

import com.station.lostfound.common.Constants;
import com.station.lostfound.entity.ClaimRecord;
import com.station.lostfound.mapper.ClaimRecordMapper;
import com.station.lostfound.mapper.FoundItemMapper;
import com.station.lostfound.service.ClaimService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 认领服务实现类
 */
@Service
public class ClaimServiceImpl implements ClaimService {

    @Autowired
    private ClaimRecordMapper claimRecordMapper;

    @Autowired
    private FoundItemMapper foundItemMapper;

    @Override
    public ClaimRecord findById(Long id) {
        return claimRecordMapper.findById(id);
    }

    @Override
    public List<ClaimRecord> findList(Map<String, Object> params) {
        return claimRecordMapper.findList(params);
    }

    @Override
    public List<ClaimRecord> findByClaimerId(Long claimerId) {
        return claimRecordMapper.findByClaimerId(claimerId);
    }

    @Override
    public boolean apply(ClaimRecord record) {
        // 检查是否已申请
        if (checkExists(record.getFoundItemId(), record.getClaimerId())) {
            return false;
        }
        // 默认状态为待审核
        record.setStatus(Constants.ClaimStatus.PENDING);
        return claimRecordMapper.insert(record) > 0;
    }

    @Override
    @Transactional
    public boolean review(Long id, Integer status, Long reviewerId, String remark) {
        ClaimRecord record = claimRecordMapper.findById(id);
        if (record == null) {
            return false;
        }
        // 更新认领记录
        ClaimRecord updateRecord = new ClaimRecord();
        updateRecord.setId(id);
        updateRecord.setStatus(status);
        updateRecord.setReviewerId(reviewerId);
        updateRecord.setReviewTime(LocalDateTime.now());
        updateRecord.setReviewRemark(remark);
        return claimRecordMapper.update(updateRecord) > 0;
    }

    @Override
    @Transactional
    public boolean confirmCollect(Long id) {
        ClaimRecord record = claimRecordMapper.findById(id);
        if (record == null || record.getStatus() != Constants.ClaimStatus.APPROVED) {
            return false;
        }
        // 更新认领记录状态为已领取
        ClaimRecord updateRecord = new ClaimRecord();
        updateRecord.setId(id);
        updateRecord.setStatus(Constants.ClaimStatus.COLLECTED);
        claimRecordMapper.update(updateRecord);
        // 更新物品状态为已认领
        foundItemMapper.updateStatus(record.getFoundItemId(), Constants.FoundItemStatus.CLAIMED);
        return true;
    }

    @Override
    public int countPending() {
        return claimRecordMapper.countPending();
    }

    @Override
    public int countSuccess() {
        return claimRecordMapper.countSuccess();
    }

    @Override
    public boolean checkExists(Long foundItemId, Long claimerId) {
        return claimRecordMapper.checkExists(foundItemId, claimerId) > 0;
    }
}
