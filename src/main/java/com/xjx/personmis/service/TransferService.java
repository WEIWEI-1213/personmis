package com.xjx.personmis.service;

import com.xjx.personmis.entity.Transfer;

import java.util.Map;

public interface TransferService {
    public Transfer getBeforePost(int id);
    public  String addTransfer(Transfer transfer);
    public Map<String, Object> getTransfer(Transfer transfer);
    public  Map<String, Object> selectTransfersByCon(Transfer transfer);
}
