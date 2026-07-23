package com.xjx.personmis.service;

import com.xjx.personmis.entity.PeriodByCon;
import com.xjx.personmis.entity.Staff;
import com.xjx.personmis.entity.StaffByCon;

import java.util.Map;

public interface StaffService {
    String addStaff(Staff staff);
    Map<String, Object> selectStaffByPage(StaffByCon staffByCon);
    Map<String, Object> selectStaffByCon(StaffByCon staffByCon);
    Staff getStaffDetail(int id);
    String updateStaff(Staff staff);
    Map<String, Object> selectPeriodsByPage(PeriodByCon periodByCon);
    Map<String, Object> selectPeriodByCon(PeriodByCon periodByCon);
    String periodOp(int id, String status);
    String deleteStaff(int id);
}
