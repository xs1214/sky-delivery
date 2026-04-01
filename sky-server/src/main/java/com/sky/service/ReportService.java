package com.sky.service;

import com.sky.vo.TurnoverReportVO;

import java.time.LocalDate;

public interface ReportService {
    /**
     * 统计指定时间内的营业额
     */
    TurnoverReportVO turnoverStatistics(LocalDate begin, LocalDate end);
}
