package com.xjx.personmis.service;

import com.xjx.personmis.entity.Quit;

import java.util.Map;

public interface QuitService {
    String addQuit(Quit quit);
    Map<String, Object> getQuit(Quit quit);
    Map<String, Object> selectQuitsByCon(Quit quit);
}
