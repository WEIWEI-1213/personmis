package com.xjx.personmis.service;

import com.xjx.personmis.entity.Report;

import java.util.Map;

public interface ReportService {
    Map<String, Object> getNewStaffReport(Report report);
    Map<String, Object> getQuitStaffReport(Report report);
    Map<String, Object> getTransferReport(Report report);
}
