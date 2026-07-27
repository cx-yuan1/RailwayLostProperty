package com.station.lostfound.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 编码生成工具类
 */
public class CodeGenerator {

    private CodeGenerator() {}

    private static final AtomicInteger SEQUENCE = new AtomicInteger(0);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    /**
     * 生成物品编码
     * 格式: FI + 年月日时分秒 + 4位序列号
     * @return 物品编码
     */
    public static String generateItemCode() {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        int seq = SEQUENCE.incrementAndGet() % 10000;
        return String.format("FI%s%04d", timestamp, seq);
    }

    /**
     * 重置序列号（每天重置）
     */
    public static void resetSequence() {
        SEQUENCE.set(0);
    }
}
